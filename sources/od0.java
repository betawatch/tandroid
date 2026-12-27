// default package

import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        StringBuilder l = uwb.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = ufe.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        l.append(z ? "H" : "M");
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static od0 b(byte[] bArr) {
        try {
            wg1 wg1Var = new wg1(bArr.length, bArr);
            wg1Var.m();
            int f = wg1Var.f(7);
            if (f != 1) {
                flf.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = wg1Var.f(3);
            int f3 = wg1Var.f(5);
            boolean e = wg1Var.e();
            int i = wg1Var.e() ? wg1Var.e() ? 12 : 10 : 8;
            wg1Var.n(13);
            String a = a(f2, f3, i, e);
            if (wg1Var.b() <= 0) {
                return new od0(i, a);
            }
            wg1Var.m();
            int f4 = wg1Var.f(4);
            if (f4 != 1) {
                flf.f("Av1Config", "Unsupported obu_type: " + f4);
                return new od0(i, a);
            }
            if (wg1Var.e()) {
                flf.f("Av1Config", "Unsupported obu_extension_flag");
                return new od0(i, a);
            }
            boolean e2 = wg1Var.e();
            wg1Var.m();
            if (e2 && wg1Var.f(8) > 127) {
                flf.f("Av1Config", "Excessive obu_size");
                return new od0(i, a);
            }
            int f5 = wg1Var.f(3);
            wg1Var.m();
            if (wg1Var.e()) {
                flf.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new od0(i, a);
            }
            if (wg1Var.e()) {
                flf.f("Av1Config", "Unsupported timing_info_present_flag");
                return new od0(i, a);
            }
            if (wg1Var.e()) {
                flf.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new od0(i, a);
            }
            int f6 = wg1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                wg1Var.n(12);
                if (wg1Var.f(5) > 7) {
                    wg1Var.m();
                }
            }
            int f7 = wg1Var.f(4);
            int f8 = wg1Var.f(4);
            wg1Var.n(f7 + 1);
            wg1Var.n(f8 + 1);
            if (wg1Var.e()) {
                wg1Var.n(7);
            }
            wg1Var.n(7);
            boolean e3 = wg1Var.e();
            if (e3) {
                wg1Var.n(2);
            }
            if ((wg1Var.e() ? 2 : wg1Var.f(1)) > 0 && !wg1Var.e()) {
                wg1Var.n(1);
            }
            if (e3) {
                wg1Var.n(3);
            }
            wg1Var.n(3);
            boolean e4 = wg1Var.e();
            if (f5 == 2 && e4) {
                wg1Var.m();
            }
            if (f5 != 1 && wg1Var.e()) {
                z = true;
            }
            if (!wg1Var.e()) {
                return new od0(i, a);
            }
            int f9 = wg1Var.f(8);
            int f10 = wg1Var.f(8);
            return new od0(i, kq2.i(f9), ((z || f9 != 1 || f10 != 13 || wg1Var.f(8) != 0) ? wg1Var.f(1) : 1) == 1 ? 1 : 2, kq2.j(f10), a);
        } catch (RuntimeException e5) {
            throw wd8.a("Error parsing AV1 config", e5);
        }
    }

    public od0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
