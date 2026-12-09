// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class o5f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        jh6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        mc8.i();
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
            j07.u(sb, "Must be called on ", name2, " thread, but got ", name);
            ffc.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        bqb.d(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            jh6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            jh6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        c9d.i("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        c9d.i(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        bqb.d(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        bqb.b();
    }
}
