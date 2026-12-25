// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cv8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final bv8 b;
    public boolean c;

    public cv8(bv8 bv8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bv8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : i1e.t("EGL_EXT_protected_content")) {
                return i1e.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (u95 e2) {
            b2e.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (cv8.class) {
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
                bv8 bv8Var = this.b;
                bv8Var.b.getClass();
                bv8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
