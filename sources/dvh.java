// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class dvh {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        ji6.l(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        q78.d();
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
            ss6.x(sb, "Must be called on ", name2, " thread, but got ", name);
            wte.j(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        vce.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            ji6.l("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ji6.l(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        i1g.h("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        i1g.h(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        vce.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        vce.a();
    }
}
