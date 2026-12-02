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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ee6 extends TextureView implements ax9, TextureView.SurfaceTextureListener {
    public final co4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public ee6(Context context, co4 co4Var) {
        super(context);
        this.a = co4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // ax9
    public final void a(int i, int i2) {
        ol.d3(new nt((Object) this, i, i2, (byte) 9));
    }

    @Override // ax9
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // ax9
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
        uv9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        uv9.I(this, new ce6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        yd6 yd6Var = (yd6) this.a.b;
        if (!yd6Var.y) {
            yd6Var.onFirstFrameRendered();
        }
        ee6 ee6Var = yd6Var.e;
        if (ee6Var != null && ee6Var.isAvailable() && gc6.e(512)) {
            int videoWidth = yd6Var.e.getVideoWidth();
            int videoHeight = yd6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (yd6Var.e.getMeasuredWidth() < yd6Var.getMeasuredWidth() || yd6Var.e.getMeasuredHeight() < yd6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - yd6Var.n >= 100) {
                    yd6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = Math.max(1, Math.round((videoHeight * 48) / videoWidth));
                    } else {
                        i2 = Math.max(1, Math.round((videoWidth * 48) / videoHeight));
                        i = 48;
                    }
                    Bitmap bitmap = yd6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || yd6Var.h.getHeight() != i) {
                        yd6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        yd6Var.e.getBitmap(yd6Var.h);
                        Utilities.stackBlurBitmap(yd6Var.h, 3);
                        y81 y81Var = yd6Var.f;
                        y81Var.c = yd6Var.h;
                        y81Var.invalidate();
                    } catch (Exception e) {
                        ve4.g(e, true);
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
