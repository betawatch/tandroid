// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class nif {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return jlf.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return jlf.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        nn6.k(le9.l(i2, "negative size: "));
        return null;
    }

    public static void b(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        nn6.k(jlf.a(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void c(int i, String str, boolean z) {
        if (z) {
            return;
        }
        nn6.k(jlf.a(str, Integer.valueOf(i)));
    }

    public static void d(long j, String str, boolean z) {
        if (z) {
            return;
        }
        nn6.k(jlf.a(str, Long.valueOf(j)));
    }

    public static void e(Object obj, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void f(boolean z) {
        if (z) {
            return;
        }
        ce8.d();
    }

    public static void g(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        nn6.k(jlf.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void h(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        nn6.k(jlf.a(str, obj));
    }

    public static void i(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        nn6.k(jlf.a(str, obj, obj2));
    }

    public static void j(int i, int i2) {
        String a;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                a = jlf.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    nn6.k(le9.l(i2, "negative size: "));
                    return;
                }
                a = jlf.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(a);
        }
    }

    public static void k(Object obj) {
        obj.getClass();
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        ild.c(str);
    }

    public static void m(int i, int i2) {
        if (i < 0 || i > i2) {
            au3.e(a(i, i2, "index"));
        }
    }

    public static void n(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? a(i, i3, "start index") : (i2 < 0 || i2 > i3) ? a(i2, i3, "end index") : jlf.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void o(int i, String str, boolean z) {
        if (z) {
            return;
        }
        wzb.b(jlf.a(str, Integer.valueOf(i)));
    }

    public static void p(Object obj, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void q(boolean z) {
        if (z) {
            return;
        }
        wzb.a();
    }

    public static void r(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        wzb.b(jlf.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void s(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        wzb.b(jlf.a(str, obj));
    }
}
