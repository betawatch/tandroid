// default package

import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ec0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public ec0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = gp9.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = nkc.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static ec0 b(byte[] bArr) {
        try {
            jf1 jf1Var = new jf1(bArr.length, bArr);
            jf1Var.m();
            int f = jf1Var.f(7);
            if (f != 1) {
                hod.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = jf1Var.f(3);
            int f3 = jf1Var.f(5);
            boolean e = jf1Var.e();
            int i = jf1Var.e() ? jf1Var.e() ? 12 : 10 : 8;
            jf1Var.n(13);
            String a = a(f2, f3, i, e);
            if (jf1Var.b() <= 0) {
                return new ec0(i, a);
            }
            jf1Var.m();
            int f4 = jf1Var.f(4);
            if (f4 != 1) {
                hod.e("Av1Config", "Unsupported obu_type: " + f4);
                return new ec0(i, a);
            }
            if (jf1Var.e()) {
                hod.e("Av1Config", "Unsupported obu_extension_flag");
                return new ec0(i, a);
            }
            boolean e2 = jf1Var.e();
            jf1Var.m();
            if (e2 && jf1Var.f(8) > 127) {
                hod.e("Av1Config", "Excessive obu_size");
                return new ec0(i, a);
            }
            int f5 = jf1Var.f(3);
            jf1Var.m();
            if (jf1Var.e()) {
                hod.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new ec0(i, a);
            }
            if (jf1Var.e()) {
                hod.e("Av1Config", "Unsupported timing_info_present_flag");
                return new ec0(i, a);
            }
            if (jf1Var.e()) {
                hod.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new ec0(i, a);
            }
            int f6 = jf1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                jf1Var.n(12);
                if (jf1Var.f(5) > 7) {
                    jf1Var.m();
                }
            }
            int f7 = jf1Var.f(4);
            int f8 = jf1Var.f(4);
            jf1Var.n(f7 + 1);
            jf1Var.n(f8 + 1);
            if (jf1Var.e()) {
                jf1Var.n(7);
            }
            jf1Var.n(7);
            boolean e3 = jf1Var.e();
            if (e3) {
                jf1Var.n(2);
            }
            if ((jf1Var.e() ? 2 : jf1Var.f(1)) > 0 && !jf1Var.e()) {
                jf1Var.n(1);
            }
            if (e3) {
                jf1Var.n(3);
            }
            jf1Var.n(3);
            boolean e4 = jf1Var.e();
            if (f5 == 2 && e4) {
                jf1Var.m();
            }
            if (f5 != 1 && jf1Var.e()) {
                z = true;
            }
            if (!jf1Var.e()) {
                return new ec0(i, a);
            }
            int f9 = jf1Var.f(8);
            int f10 = jf1Var.f(8);
            return new ec0(i, bo2.f(f9), ((z || f9 != 1 || f10 != 13 || jf1Var.f(8) != 0) ? jf1Var.f(1) : 1) == 1 ? 1 : 2, bo2.g(f10), a);
        } catch (RuntimeException e5) {
            throw r58.a("Error parsing AV1 config", e5);
        }
    }

    public ec0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
