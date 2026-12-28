// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class on8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final nn8 b;
    public boolean c;

    public on8(nn8 nn8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = nn8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : ncg.t("EGL_EXT_protected_content")) {
                return ncg.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (o55 e2) {
            cdg.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (on8.class) {
            if (!e) {
                d = a(context);
                e = true;
            }
            z = d != 0;
        }
        return z;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            if (!this.c) {
                nn8 nn8Var = this.b;
                nn8Var.b.getClass();
                nn8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
