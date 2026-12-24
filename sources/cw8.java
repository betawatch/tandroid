// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cw8 extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final bw8 b;
    public boolean c;

    public cw8(bw8 bw8Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = bw8Var;
        this.a = z;
    }

    public static int a(Context context) {
        try {
            int i = Build.VERSION.SDK_INT;
            if ((i < 24 || (i < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL) || !context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) ? false : q2e.t("EGL_EXT_protected_content")) {
                return q2e.t("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            return 0;
        } catch (w95 e2) {
            j3e.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        boolean z;
        synchronized (cw8.class) {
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
                bw8 bw8Var = this.b;
                bw8Var.b.getClass();
                bw8Var.b.sendEmptyMessage(2);
                this.c = true;
            }
        }
    }
}
