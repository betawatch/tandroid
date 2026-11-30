// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ni8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final mi8 b;
    public boolean c;

    public ni8(mi8 mi8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = mi8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : hse.b("EGL_EXT_protected_content")) {
                return hse.b("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (yz4 e2) {
            xjd.c("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (ni8.class) {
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
                mi8 mi8Var = this.b;
                mi8Var.b.getClass();
                mi8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
