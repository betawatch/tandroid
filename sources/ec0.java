// default package

import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        StringBuilder m = op9.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = wkc.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static ec0 b(byte[] bArr) {
        try {
            kf1 kf1Var = new kf1(bArr.length, bArr);
            kf1Var.m();
            int f = kf1Var.f(7);
            if (f != 1) {
                ood.f("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = kf1Var.f(3);
            int f3 = kf1Var.f(5);
            boolean e = kf1Var.e();
            int i = kf1Var.e() ? kf1Var.e() ? 12 : 10 : 8;
            kf1Var.n(13);
            String a = a(f2, f3, i, e);
            if (kf1Var.b() <= 0) {
                return new ec0(i, a);
            }
            kf1Var.m();
            int f4 = kf1Var.f(4);
            if (f4 != 1) {
                ood.e("Av1Config", "Unsupported obu_type: " + f4);
                return new ec0(i, a);
            }
            if (kf1Var.e()) {
                ood.e("Av1Config", "Unsupported obu_extension_flag");
                return new ec0(i, a);
            }
            boolean e2 = kf1Var.e();
            kf1Var.m();
            if (e2 && kf1Var.f(8) > 127) {
                ood.e("Av1Config", "Excessive obu_size");
                return new ec0(i, a);
            }
            int f5 = kf1Var.f(3);
            kf1Var.m();
            if (kf1Var.e()) {
                ood.e("Av1Config", "Unsupported reduced_still_picture_header");
                return new ec0(i, a);
            }
            if (kf1Var.e()) {
                ood.e("Av1Config", "Unsupported timing_info_present_flag");
                return new ec0(i, a);
            }
            if (kf1Var.e()) {
                ood.e("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new ec0(i, a);
            }
            int f6 = kf1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                kf1Var.n(12);
                if (kf1Var.f(5) > 7) {
                    kf1Var.m();
                }
            }
            int f7 = kf1Var.f(4);
            int f8 = kf1Var.f(4);
            kf1Var.n(f7 + 1);
            kf1Var.n(f8 + 1);
            if (kf1Var.e()) {
                kf1Var.n(7);
            }
            kf1Var.n(7);
            boolean e3 = kf1Var.e();
            if (e3) {
                kf1Var.n(2);
            }
            if ((kf1Var.e() ? 2 : kf1Var.f(1)) > 0 && !kf1Var.e()) {
                kf1Var.n(1);
            }
            if (e3) {
                kf1Var.n(3);
            }
            kf1Var.n(3);
            boolean e4 = kf1Var.e();
            if (f5 == 2 && e4) {
                kf1Var.m();
            }
            if (f5 != 1 && kf1Var.e()) {
                z = true;
            }
            if (!kf1Var.e()) {
                return new ec0(i, a);
            }
            int f9 = kf1Var.f(8);
            int f10 = kf1Var.f(8);
            return new ec0(i, bo2.f(f9), ((z || f9 != 1 || f10 != 13 || kf1Var.f(8) != 0) ? kf1Var.f(1) : 1) == 1 ? 1 : 2, bo2.g(f10), a);
        } catch (RuntimeException e5) {
            throw c68.a("Error parsing AV1 config", e5);
        }
    }

    public ec0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
