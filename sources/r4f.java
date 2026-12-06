// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class r4f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        eg6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        hb8.i();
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
            ez6.u(sb, "Must be called on ", name2, " thread, but got ", name);
            lec.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        fpb.c(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            eg6.i("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            eg6.i(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        i8d.i("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        i8d.i(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        fpb.c(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        fpb.b();
    }
}
