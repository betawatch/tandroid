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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dn6 extends TextureView implements l8a, TextureView.SurfaceTextureListener {
    public final yo4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public dn6(Context context, yo4 yo4Var) {
        super(context);
        this.a = yo4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // l8a
    public final void a(int i, int i2) {
        an.h3(new av((Object) this, i, i2, (byte) 8));
    }

    @Override // l8a
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // l8a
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
        f7a.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        f7a.I(this, new bn6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        xm6 xm6Var = (xm6) this.a.b;
        if (!xm6Var.y) {
            xm6Var.onFirstFrameRendered();
        }
        dn6 dn6Var = xm6Var.e;
        if (dn6Var != null && dn6Var.isAvailable() && gl6.e(512)) {
            int videoWidth = xm6Var.e.getVideoWidth();
            int videoHeight = xm6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (xm6Var.e.getMeasuredWidth() < xm6Var.getMeasuredWidth() || xm6Var.e.getMeasuredHeight() < xm6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - xm6Var.n >= 100) {
                    xm6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = dd9.e(videoHeight * 48, videoWidth, 1);
                    } else {
                        i2 = dd9.e(videoWidth * 48, videoHeight, 1);
                        i = 48;
                    }
                    Bitmap bitmap = xm6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || xm6Var.h.getHeight() != i) {
                        xm6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        xm6Var.e.getBitmap(xm6Var.h);
                        Utilities.stackBlurBitmap(xm6Var.h, 3);
                        xa1 xa1Var = xm6Var.f;
                        xa1Var.c = xm6Var.h;
                        xa1Var.invalidate();
                    } catch (Exception e) {
                        lk4.g(e, true);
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
