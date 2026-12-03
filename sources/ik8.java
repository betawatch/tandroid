// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ik8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final hk8 b;
    public boolean c;

    public ik8(hk8 hk8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = hk8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : jue.b("EGL_EXT_protected_content")) {
                return jue.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (o15 e2) {
            amd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (ik8.class) {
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
                hk8 hk8Var = this.b;
                hk8Var.b.getClass();
                hk8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
