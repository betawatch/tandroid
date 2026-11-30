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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class mc6 extends TextureView implements iv9, TextureView.SurfaceTextureListener {
    public final bj4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public mc6(Context context, bj4 bj4Var) {
        super(context);
        this.a = bj4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // iv9
    public final void a(int i, int i2) {
        hl.d3(new at((Object) this, i, i2, (byte) 9));
    }

    @Override // iv9
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // iv9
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
        bu9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        bu9.I(this, new kc6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        gc6 gc6Var = (gc6) this.a.b;
        if (!gc6Var.y) {
            gc6Var.onFirstFrameRendered();
        }
        mc6 mc6Var = gc6Var.e;
        if (mc6Var != null && mc6Var.isAvailable() && oa6.e(512)) {
            int videoWidth = gc6Var.e.getVideoWidth();
            int videoHeight = gc6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (gc6Var.e.getMeasuredWidth() < gc6Var.getMeasuredWidth() || gc6Var.e.getMeasuredHeight() < gc6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - gc6Var.n >= 100) {
                    gc6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = Math.max(1, Math.round((videoHeight * 48) / videoWidth));
                    } else {
                        i2 = Math.max(1, Math.round((videoWidth * 48) / videoHeight));
                        i = 48;
                    }
                    Bitmap bitmap = gc6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || gc6Var.h.getHeight() != i) {
                        gc6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        gc6Var.e.getBitmap(gc6Var.h);
                        Utilities.stackBlurBitmap(gc6Var.h, 3);
                        b81 b81Var = gc6Var.f;
                        b81Var.c = gc6Var.h;
                        b81Var.invalidate();
                    } catch (Exception e) {
                        ed4.g(e, true);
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
