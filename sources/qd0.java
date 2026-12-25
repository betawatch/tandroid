// default package

import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qd0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public qd0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder l = bxb.l(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = swc.a;
        Locale locale = Locale.US;
        l.append(String.format(locale, "%02d", objArr));
        l.append(z ? "H" : "M");
        l.append(".");
        l.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return l.toString();
    }

    public static qd0 b(byte[] bArr) {
        try {
            bh1 bh1Var = new bh1(bArr.length, bArr);
            bh1Var.m();
            int f = bh1Var.f(7);
            if (f != 1) {
                b2e.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = bh1Var.f(3);
            int f3 = bh1Var.f(5);
            boolean e = bh1Var.e();
            int i = bh1Var.e() ? bh1Var.e() ? 12 : 10 : 8;
            bh1Var.n(13);
            String a = a(f2, f3, i, e);
            if (bh1Var.b() <= 0) {
                return new qd0(i, a);
            }
            bh1Var.m();
            int f4 = bh1Var.f(4);
            if (f4 != 1) {
                b2e.f("Av1Config", "Unsupported obu_type: " + f4);
                return new qd0(i, a);
            }
            if (bh1Var.e()) {
                b2e.f("Av1Config", "Unsupported obu_extension_flag");
                return new qd0(i, a);
            }
            boolean e2 = bh1Var.e();
            bh1Var.m();
            if (e2 && bh1Var.f(8) > 127) {
                b2e.f("Av1Config", "Excessive obu_size");
                return new qd0(i, a);
            }
            int f5 = bh1Var.f(3);
            bh1Var.m();
            if (bh1Var.e()) {
                b2e.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new qd0(i, a);
            }
            if (bh1Var.e()) {
                b2e.f("Av1Config", "Unsupported timing_info_present_flag");
                return new qd0(i, a);
            }
            if (bh1Var.e()) {
                b2e.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new qd0(i, a);
            }
            int f6 = bh1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                bh1Var.n(12);
                if (bh1Var.f(5) > 7) {
                    bh1Var.m();
                }
            }
            int f7 = bh1Var.f(4);
            int f8 = bh1Var.f(4);
            bh1Var.n(f7 + 1);
            bh1Var.n(f8 + 1);
            if (bh1Var.e()) {
                bh1Var.n(7);
            }
            bh1Var.n(7);
            boolean e3 = bh1Var.e();
            if (e3) {
                bh1Var.n(2);
            }
            if ((bh1Var.e() ? 2 : bh1Var.f(1)) > 0 && !bh1Var.e()) {
                bh1Var.n(1);
            }
            if (e3) {
                bh1Var.n(3);
            }
            bh1Var.n(3);
            boolean e4 = bh1Var.e();
            if (f5 == 2 && e4) {
                bh1Var.m();
            }
            if (f5 != 1 && bh1Var.e()) {
                z = true;
            }
            if (!bh1Var.e()) {
                return new qd0(i, a);
            }
            int f9 = bh1Var.f(8);
            int f10 = bh1Var.f(8);
            return new qd0(i, rq2.i(f9), ((z || f9 != 1 || f10 != 13 || bh1Var.f(8) != 0) ? bh1Var.f(1) : 1) == 1 ? 1 : 2, rq2.j(f10), a);
        } catch (RuntimeException e5) {
            throw be8.a("Error parsing AV1 config", e5);
        }
    }

    public qd0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
