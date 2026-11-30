// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fh8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final eh8 b;
    public boolean c;

    public fh8(eh8 eh8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = eh8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : lqe.b("EGL_EXT_protected_content")) {
                return lqe.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (dz4 e2) {
            bid.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (fh8.class) {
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
                eh8 eh8Var = this.b;
                eh8Var.b.getClass();
                eh8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
