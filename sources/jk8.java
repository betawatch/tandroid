// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jk8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final ik8 b;
    public boolean c;

    public jk8(ik8 ik8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = ik8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : jue.b("EGL_EXT_protected_content")) {
                return jue.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (q15 e2) {
            amd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (jk8.class) {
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
                ik8 ik8Var = this.b;
                ik8Var.b.getClass();
                ik8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
