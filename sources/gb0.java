// default package

import java.util.Locale;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class gb0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public gb0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder l = nm9.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = mhc.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        l.append(z ? "H" : "M");
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static gb0 b(byte[] bArr) {
        try {
            ne1 ne1Var = new ne1(bArr.length, bArr);
            ne1Var.m();
            int f = ne1Var.f(7);
            if (f != 1) {
                bld.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = ne1Var.f(3);
            int f3 = ne1Var.f(5);
            boolean e = ne1Var.e();
            int i = ne1Var.e() ? ne1Var.e() ? 12 : 10 : 8;
            ne1Var.n(13);
            String a = a(f2, f3, i, e);
            if (ne1Var.b() <= 0) {
                return new gb0(i, a);
            }
            ne1Var.m();
            int f4 = ne1Var.f(4);
            if (f4 != 1) {
                bld.e("Av1Config", "Unsupported obu_type: " + f4);
                return new gb0(i, a);
            }
            if (ne1Var.e()) {
                bld.e("Av1Config", "Unsupported obu_extension_flag");
                return new gb0(i, a);
            }
            boolean e2 = ne1Var.e();
            ne1Var.m();
            if (e2 && ne1Var.f(8) > 127) {
                bld.e("Av1Config", "Excessive obu_size");
                return new gb0(i, a);
            }
            int f5 = ne1Var.f(3);
            ne1Var.m();
            if (ne1Var.e()) {
                bld.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new gb0(i, a);
            }
            if (ne1Var.e()) {
                bld.e("Av1Config", "Unsupported timing_info_present_flag");
                return new gb0(i, a);
            }
            if (ne1Var.e()) {
                bld.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new gb0(i, a);
            }
            int f6 = ne1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                ne1Var.n(12);
                if (ne1Var.f(5) > 7) {
                    ne1Var.m();
                }
            }
            int f7 = ne1Var.f(4);
            int f8 = ne1Var.f(4);
            ne1Var.n(f7 + 1);
            ne1Var.n(f8 + 1);
            if (ne1Var.e()) {
                ne1Var.n(7);
            }
            ne1Var.n(7);
            boolean e3 = ne1Var.e();
            if (e3) {
                ne1Var.n(2);
            }
            if ((ne1Var.e() ? 2 : ne1Var.f(1)) > 0 && !ne1Var.e()) {
                ne1Var.n(1);
            }
            if (e3) {
                ne1Var.n(3);
            }
            ne1Var.n(3);
            boolean e4 = ne1Var.e();
            if (f5 == 2 && e4) {
                ne1Var.m();
            }
            if (f5 != 1 && ne1Var.e()) {
                z = true;
            }
            if (!ne1Var.e()) {
                return new gb0(i, a);
            }
            int f9 = ne1Var.f(8);
            int f10 = ne1Var.f(8);
            return new gb0(i, en2.f(f9), ((z || f9 != 1 || f10 != 13 || ne1Var.f(8) != 0) ? ne1Var.f(1) : 1) == 1 ? 1 : 2, en2.g(f10), a);
        } catch (RuntimeException e5) {
            throw q28.a("Error parsing AV1 config", e5);
        }
    }

    public gb0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
