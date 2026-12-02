// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tj8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final sj8 b;
    public boolean c;

    public tj8(sj8 sj8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = sj8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : lte.b("EGL_EXT_protected_content")) {
                return lte.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (u05 e2) {
            bld.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (tj8.class) {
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
                sj8 sj8Var = this.b;
                sj8Var.b.getClass();
                sj8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
