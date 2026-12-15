// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class n7f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        ji6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        ld8.h();
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            g37.u(sb, "Must be called on ", name2, " thread, but got ", name);
            rfc.i(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        vrb.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            ji6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ji6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        bbd.f("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        bbd.f(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        vrb.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        vrb.a();
    }
}
