// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rj8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final qj8 b;
    public boolean c;

    public rj8(qj8 qj8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = qj8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : kte.b("EGL_EXT_protected_content")) {
                return kte.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (v05 e2) {
            ald.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (rj8.class) {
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
                qj8 qj8Var = this.b;
                qj8Var.b.getClass();
                qj8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
