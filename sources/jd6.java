// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class jd6 extends TextureView implements lw9, TextureView.SurfaceTextureListener {
    public final th4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public jd6(Context context, th4 th4Var) {
        super(context);
        this.a = th4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // lw9
    public final void a(int i, int i2) {
        gl.d3(new zs((Object) this, i, i2, (byte) 9));
    }

    @Override // lw9
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // lw9
    public Surface getSurface() {
        return this.b;
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int defaultSize = View.getDefaultSize(ConnectionsManager.DEFAULT_DATACENTER_ID, i);
        int defaultSize2 = View.getDefaultSize(ConnectionsManager.DEFAULT_DATACENTER_ID, i2);
        int i4 = this.d;
        if (i4 <= 0 || (i3 = this.e) <= 0 || defaultSize <= 0 || defaultSize2 <= 0) {
            setMeasuredDimension(defaultSize, defaultSize2);
        } else {
            float f = i4 / i3;
            setMeasuredDimension(Math.min(defaultSize, Math.round(defaultSize2 * f)), Math.min(defaultSize2, Math.round(defaultSize / f)));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.b = new Surface(surfaceTexture);
        ev9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        ev9.I(this, new hd6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        dd6 dd6Var = (dd6) this.a.b;
        if (!dd6Var.y) {
            dd6Var.onFirstFrameRendered();
        }
        jd6 jd6Var = dd6Var.e;
        if (jd6Var != null && jd6Var.isAvailable() && mb6.e(512)) {
            int videoWidth = dd6Var.e.getVideoWidth();
            int videoHeight = dd6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (dd6Var.e.getMeasuredWidth() < dd6Var.getMeasuredWidth() || dd6Var.e.getMeasuredHeight() < dd6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - dd6Var.n >= 100) {
                    dd6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = Math.max(1, Math.round((videoHeight * 48) / videoWidth));
                    } else {
                        i2 = Math.max(1, Math.round((videoWidth * 48) / videoHeight));
                        i = 48;
                    }
                    Bitmap bitmap = dd6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || dd6Var.h.getHeight() != i) {
                        dd6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        dd6Var.e.getBitmap(dd6Var.h);
                        Utilities.stackBlurBitmap(dd6Var.h, 3);
                        m81 m81Var = dd6Var.f;
                        m81Var.c = dd6Var.h;
                        m81Var.invalidate();
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        c();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.c = isAttachedToWindow() && i == 0 && isShown();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
