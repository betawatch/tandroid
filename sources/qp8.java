// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qp8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final pp8 b;
    public boolean c;

    public qp8(pp8 pp8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = pp8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : e2f.b("EGL_EXT_protected_content")) {
                return e2f.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (j45 e2) {
            rtd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (qp8.class) {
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
                pp8 pp8Var = this.b;
                pp8Var.b.getClass();
                pp8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
