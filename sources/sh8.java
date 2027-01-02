// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sh8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final rh8 b;
    public boolean c;

    public sh8(rh8 rh8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = rh8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : kng.t("EGL_EXT_protected_content")) {
                return kng.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (z05 e2) {
            dog.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (sh8.class) {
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
                rh8 rh8Var = this.b;
                rh8Var.b.getClass();
                rh8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
