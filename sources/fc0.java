// default package

import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fc0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public fc0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder l = ss9.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = smc.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        l.append(z ? "H" : "M");
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static fc0 b(byte[] bArr) {
        try {
            nf1 nf1Var = new nf1(bArr.length, bArr);
            nf1Var.m();
            int f = nf1Var.f(7);
            if (f != 1) {
                nqd.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = nf1Var.f(3);
            int f3 = nf1Var.f(5);
            boolean e = nf1Var.e();
            int i = nf1Var.e() ? nf1Var.e() ? 12 : 10 : 8;
            nf1Var.n(13);
            String a = a(f2, f3, i, e);
            if (nf1Var.b() <= 0) {
                return new fc0(i, a);
            }
            nf1Var.m();
            int f4 = nf1Var.f(4);
            if (f4 != 1) {
                nqd.e("Av1Config", "Unsupported obu_type: " + f4);
                return new fc0(i, a);
            }
            if (nf1Var.e()) {
                nqd.e("Av1Config", "Unsupported obu_extension_flag");
                return new fc0(i, a);
            }
            boolean e2 = nf1Var.e();
            nf1Var.m();
            if (e2 && nf1Var.f(8) > 127) {
                nqd.e("Av1Config", "Excessive obu_size");
                return new fc0(i, a);
            }
            int f5 = nf1Var.f(3);
            nf1Var.m();
            if (nf1Var.e()) {
                nqd.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new fc0(i, a);
            }
            if (nf1Var.e()) {
                nqd.e("Av1Config", "Unsupported timing_info_present_flag");
                return new fc0(i, a);
            }
            if (nf1Var.e()) {
                nqd.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new fc0(i, a);
            }
            int f6 = nf1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                nf1Var.n(12);
                if (nf1Var.f(5) > 7) {
                    nf1Var.m();
                }
            }
            int f7 = nf1Var.f(4);
            int f8 = nf1Var.f(4);
            nf1Var.n(f7 + 1);
            nf1Var.n(f8 + 1);
            if (nf1Var.e()) {
                nf1Var.n(7);
            }
            nf1Var.n(7);
            boolean e3 = nf1Var.e();
            if (e3) {
                nf1Var.n(2);
            }
            if ((nf1Var.e() ? 2 : nf1Var.f(1)) > 0 && !nf1Var.e()) {
                nf1Var.n(1);
            }
            if (e3) {
                nf1Var.n(3);
            }
            nf1Var.n(3);
            boolean e4 = nf1Var.e();
            if (f5 == 2 && e4) {
                nf1Var.m();
            }
            if (f5 != 1 && nf1Var.e()) {
                z = true;
            }
            if (!nf1Var.e()) {
                return new fc0(i, a);
            }
            int f9 = nf1Var.f(8);
            int f10 = nf1Var.f(8);
            return new fc0(i, no2.f(f9), ((z || f9 != 1 || f10 != 13 || nf1Var.f(8) != 0) ? nf1Var.f(1) : 1) == 1 ? 1 : 2, no2.g(f10), a);
        } catch (RuntimeException e5) {
            throw y68.a("Error parsing AV1 config", e5);
        }
    }

    public fc0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
