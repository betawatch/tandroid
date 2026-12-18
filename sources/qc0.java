// default package

import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qc0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public qc0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = le9.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = ovc.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static qc0 b(byte[] bArr) {
        try {
            eg1 eg1Var = new eg1(bArr.length, bArr);
            eg1Var.m();
            int f = eg1Var.f(7);
            if (f != 1) {
                v0e.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = eg1Var.f(3);
            int f3 = eg1Var.f(5);
            boolean e = eg1Var.e();
            int i = eg1Var.e() ? eg1Var.e() ? 12 : 10 : 8;
            eg1Var.n(13);
            String a = a(f2, f3, i, e);
            if (eg1Var.b() <= 0) {
                return new qc0(i, a);
            }
            eg1Var.m();
            int f4 = eg1Var.f(4);
            if (f4 != 1) {
                v0e.f("Av1Config", "Unsupported obu_type: " + f4);
                return new qc0(i, a);
            }
            if (eg1Var.e()) {
                v0e.f("Av1Config", "Unsupported obu_extension_flag");
                return new qc0(i, a);
            }
            boolean e2 = eg1Var.e();
            eg1Var.m();
            if (e2 && eg1Var.f(8) > 127) {
                v0e.f("Av1Config", "Excessive obu_size");
                return new qc0(i, a);
            }
            int f5 = eg1Var.f(3);
            eg1Var.m();
            if (eg1Var.e()) {
                v0e.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new qc0(i, a);
            }
            if (eg1Var.e()) {
                v0e.f("Av1Config", "Unsupported timing_info_present_flag");
                return new qc0(i, a);
            }
            if (eg1Var.e()) {
                v0e.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new qc0(i, a);
            }
            int f6 = eg1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                eg1Var.n(12);
                if (eg1Var.f(5) > 7) {
                    eg1Var.m();
                }
            }
            int f7 = eg1Var.f(4);
            int f8 = eg1Var.f(4);
            eg1Var.n(f7 + 1);
            eg1Var.n(f8 + 1);
            if (eg1Var.e()) {
                eg1Var.n(7);
            }
            eg1Var.n(7);
            boolean e3 = eg1Var.e();
            if (e3) {
                eg1Var.n(2);
            }
            if ((eg1Var.e() ? 2 : eg1Var.f(1)) > 0 && !eg1Var.e()) {
                eg1Var.n(1);
            }
            if (e3) {
                eg1Var.n(3);
            }
            eg1Var.n(3);
            boolean e4 = eg1Var.e();
            if (f5 == 2 && e4) {
                eg1Var.m();
            }
            if (f5 != 1 && eg1Var.e()) {
                z = true;
            }
            if (!eg1Var.e()) {
                return new qc0(i, a);
            }
            int f9 = eg1Var.f(8);
            int f10 = eg1Var.f(8);
            return new qc0(i, rp2.i(f9), ((z || f9 != 1 || f10 != 13 || eg1Var.f(8) != 0) ? eg1Var.f(1) : 1) == 1 ? 1 : 2, rp2.j(f10), a);
        } catch (RuntimeException e5) {
            throw md8.a("Error parsing AV1 config", e5);
        }
    }

    public qc0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
