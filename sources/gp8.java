// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gp8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final fp8 b;
    public boolean c;

    public gp8(fp8 fp8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = fp8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : agg.t("EGL_EXT_protected_content")) {
                return agg.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (p55 e2) {
            tgg.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (gp8.class) {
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
                fp8 fp8Var = this.b;
                fp8Var.b.getClass();
                fp8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
