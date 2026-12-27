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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fn6 extends TextureView implements k9a, TextureView.SurfaceTextureListener {
    public final zo4 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public fn6(Context context, zo4 zo4Var) {
        super(context);
        this.a = zo4Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // k9a
    public final void a(int i, int i2) {
        an.h3(new av((Object) this, i, i2, (byte) 8));
    }

    @Override // k9a
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // k9a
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
        e8a.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        e8a.I(this, new dn6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        zm6 zm6Var = (zm6) this.a.b;
        if (!zm6Var.y) {
            zm6Var.onFirstFrameRendered();
        }
        fn6 fn6Var = zm6Var.e;
        if (fn6Var != null && fn6Var.isAvailable() && il6.e(512)) {
            int videoWidth = zm6Var.e.getVideoWidth();
            int videoHeight = zm6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (zm6Var.e.getMeasuredWidth() < zm6Var.getMeasuredWidth() || zm6Var.e.getMeasuredHeight() < zm6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - zm6Var.n >= 100) {
                    zm6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = de9.e(videoHeight * 48, videoWidth, 1);
                    } else {
                        i2 = de9.e(videoWidth * 48, videoHeight, 1);
                        i = 48;
                    }
                    Bitmap bitmap = zm6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || zm6Var.h.getHeight() != i) {
                        zm6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        zm6Var.e.getBitmap(zm6Var.h);
                        Utilities.stackBlurBitmap(zm6Var.h, 3);
                        ya1 ya1Var = zm6Var.f;
                        ya1Var.c = zm6Var.h;
                        ya1Var.invalidate();
                    } catch (Exception e) {
                        mk4.g(e, true);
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
