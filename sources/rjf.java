// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rjf {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        to6.k(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        qe8.d();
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
            jz6.w(sb, "Must be called on ", name2, " thread, but got ", name);
            qac.i(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        qac.g(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            to6.k("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            to6.k(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        pod.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        pod.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        qac.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        qac.e();
    }
}
