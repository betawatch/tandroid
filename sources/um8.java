// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class um8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final tm8 b;
    public boolean c;

    public um8(tm8 tm8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = tm8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : uwe.b("EGL_EXT_protected_content")) {
                return uwe.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (j35 e2) {
            hod.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (um8.class) {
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
                tm8 tm8Var = this.b;
                tm8Var.b.getClass();
                tm8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
