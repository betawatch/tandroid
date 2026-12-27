// default package

import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class od0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public od0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder l = ayb.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = ghe.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        l.append(z ? "H" : "M");
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static od0 b(byte[] bArr) {
        try {
            xg1 xg1Var = new xg1(bArr.length, bArr);
            xg1Var.m();
            int f = xg1Var.f(7);
            if (f != 1) {
                rmf.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = xg1Var.f(3);
            int f3 = xg1Var.f(5);
            boolean e = xg1Var.e();
            int i = xg1Var.e() ? xg1Var.e() ? 12 : 10 : 8;
            xg1Var.n(13);
            String a = a(f2, f3, i, e);
            if (xg1Var.b() <= 0) {
                return new od0(i, a);
            }
            xg1Var.m();
            int f4 = xg1Var.f(4);
            if (f4 != 1) {
                rmf.f("Av1Config", "Unsupported obu_type: " + f4);
                return new od0(i, a);
            }
            if (xg1Var.e()) {
                rmf.f("Av1Config", "Unsupported obu_extension_flag");
                return new od0(i, a);
            }
            boolean e2 = xg1Var.e();
            xg1Var.m();
            if (e2 && xg1Var.f(8) > 127) {
                rmf.f("Av1Config", "Excessive obu_size");
                return new od0(i, a);
            }
            int f5 = xg1Var.f(3);
            xg1Var.m();
            if (xg1Var.e()) {
                rmf.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new od0(i, a);
            }
            if (xg1Var.e()) {
                rmf.f("Av1Config", "Unsupported timing_info_present_flag");
                return new od0(i, a);
            }
            if (xg1Var.e()) {
                rmf.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new od0(i, a);
            }
            int f6 = xg1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                xg1Var.n(12);
                if (xg1Var.f(5) > 7) {
                    xg1Var.m();
                }
            }
            int f7 = xg1Var.f(4);
            int f8 = xg1Var.f(4);
            xg1Var.n(f7 + 1);
            xg1Var.n(f8 + 1);
            if (xg1Var.e()) {
                xg1Var.n(7);
            }
            xg1Var.n(7);
            boolean e3 = xg1Var.e();
            if (e3) {
                xg1Var.n(2);
            }
            if ((xg1Var.e() ? 2 : xg1Var.f(1)) > 0 && !xg1Var.e()) {
                xg1Var.n(1);
            }
            if (e3) {
                xg1Var.n(3);
            }
            xg1Var.n(3);
            boolean e4 = xg1Var.e();
            if (f5 == 2 && e4) {
                xg1Var.m();
            }
            if (f5 != 1 && xg1Var.e()) {
                z = true;
            }
            if (!xg1Var.e()) {
                return new od0(i, a);
            }
            int f9 = xg1Var.f(8);
            int f10 = xg1Var.f(8);
            return new od0(i, lq2.i(f9), ((z || f9 != 1 || f10 != 13 || xg1Var.f(8) != 0) ? xg1Var.f(1) : 1) == 1 ? 1 : 2, lq2.j(f10), a);
        } catch (RuntimeException e5) {
            throw we8.a("Error parsing AV1 config", e5);
        }
    }

    public od0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
