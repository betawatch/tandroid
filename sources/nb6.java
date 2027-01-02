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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class nb6 extends TextureView implements hr9, TextureView.SurfaceTextureListener {
    public final se3 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public nb6(Context context, se3 se3Var) {
        super(context);
        this.a = se3Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // hr9
    public final void a(int i, int i2) {
        pm.h3(new nu((Object) this, i, i2, (byte) 8));
    }

    @Override // hr9
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // hr9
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
        fq9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        fq9.I(this, new lb6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        hb6 hb6Var = (hb6) this.a.b;
        if (!hb6Var.y) {
            hb6Var.onFirstFrameRendered();
        }
        nb6 nb6Var = hb6Var.e;
        if (nb6Var != null && nb6Var.isAvailable() && a3i.e(512)) {
            int videoWidth = hb6Var.e.getVideoWidth();
            int videoHeight = hb6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (hb6Var.e.getMeasuredWidth() < hb6Var.getMeasuredWidth() || hb6Var.e.getMeasuredHeight() < hb6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - hb6Var.n >= 100) {
                    hb6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = dja.f(videoHeight * 48, videoWidth, 1);
                    } else {
                        i2 = dja.f(videoWidth * 48, videoHeight, 1);
                        i = 48;
                    }
                    Bitmap bitmap = hb6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || hb6Var.h.getHeight() != i) {
                        hb6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        hb6Var.e.getBitmap(hb6Var.h);
                        Utilities.stackBlurBitmap(hb6Var.h, 3);
                        c91 c91Var = hb6Var.f;
                        c91Var.c = hb6Var.h;
                        c91Var.invalidate();
                    } catch (Exception e) {
                        xc4.g(e, true);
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
