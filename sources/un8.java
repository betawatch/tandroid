// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class un8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final tn8 b;
    public boolean c;

    public un8(tn8 tn8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = tn8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : qye.b("EGL_EXT_protected_content")) {
                return qye.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (v35 e2) {
            zpd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (un8.class) {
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
                tn8 tn8Var = this.b;
                tn8Var.b.getClass();
                tn8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
