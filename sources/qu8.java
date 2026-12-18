// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qu8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final pu8 b;
    public boolean c;

    public qu8(pu8 pu8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = pu8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : c0e.t("EGL_EXT_protected_content")) {
                return c0e.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (n85 e2) {
            v0e.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (qu8.class) {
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
                pu8 pu8Var = this.b;
                pu8Var.b.getClass();
                pu8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
