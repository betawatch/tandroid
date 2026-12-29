// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class ryh {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        ej6.j(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        s98.d();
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
            zt6.x(sb, "Must be called on ", name2, " thread, but got ", name);
            cze.h(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        rfe.b(str);
    }

    public static void f(String str) {
        if (TextUtils.isEmpty(str)) {
            ej6.j("Given String is empty or null");
        }
    }

    public static void g(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ej6.j(str2);
        }
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        i3g.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        i3g.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        rfe.b(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        rfe.a();
    }
}
