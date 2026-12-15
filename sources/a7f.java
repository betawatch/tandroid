// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class a7f {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return gaf.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return gaf.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ei6.j(ms9.j(i2, "negative size: "));
        return null;
    }

    public static void b(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        ei6.j(gaf.a(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void c(int i, String str, boolean z) {
        if (z) {
            return;
        }
        ei6.j(gaf.a(str, Integer.valueOf(i)));
    }

    public static void d(long j, String str, boolean z) {
        if (z) {
            return;
        }
        ei6.j(gaf.a(str, Long.valueOf(j)));
    }

    public static void e(String str, boolean z) {
        if (z) {
            return;
        }
        ei6.j(str);
    }

    public static void f(boolean z) {
        if (z) {
            return;
        }
        fd8.h();
    }

    public static void g(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        ei6.j(gaf.a(str, Long.valueOf(j), Long.valueOf(j2)));
    }

    public static void h(boolean z, String str, Comparable comparable) {
        if (z) {
            return;
        }
        ei6.j(gaf.a(str, comparable));
    }

    public static void i(boolean z, String str, Object obj, Comparable comparable) {
        if (z) {
            return;
        }
        ei6.j(gaf.a(str, obj, comparable));
    }

    public static void j(int i, int i2) {
        String a;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                a = gaf.a("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ei6.j(ms9.j(i2, "negative size: "));
                    return;
                }
                a = gaf.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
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
        oad.f(str);
    }

    public static void m(int i, int i2) {
        if (i < 0 || i > i2) {
            tu3.g(a(i, i2, "index"));
        }
    }

    public static void n(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? a(i, i3, "start index") : (i2 < 0 || i2 > i3) ? a(i2, i3, "end index") : gaf.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void o(String str, boolean z) {
        if (z) {
            return;
        }
        irb.b(str);
    }

    public static void p(boolean z) {
        if (z) {
            return;
        }
        irb.a();
    }
}
