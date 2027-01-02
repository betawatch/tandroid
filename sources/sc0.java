// default package

import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sc0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public sc0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        StringBuilder m = dja.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = ojf.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        m.append(z ? "H" : "M");
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static sc0 b(byte[] bArr) {
        try {
            ue1 ue1Var = new ue1(bArr.length, bArr);
            ue1Var.m();
            int f = ue1Var.f(7);
            if (f != 1) {
                dog.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = ue1Var.f(3);
            int f3 = ue1Var.f(5);
            boolean e = ue1Var.e();
            int i = ue1Var.e() ? ue1Var.e() ? 12 : 10 : 8;
            ue1Var.n(13);
            String a = a(f2, f3, i, e);
            if (ue1Var.b() <= 0) {
                return new sc0(i, a);
            }
            ue1Var.m();
            int f4 = ue1Var.f(4);
            if (f4 != 1) {
                dog.f("Av1Config", "Unsupported obu_type: " + f4);
                return new sc0(i, a);
            }
            if (ue1Var.e()) {
                dog.f("Av1Config", "Unsupported obu_extension_flag");
                return new sc0(i, a);
            }
            boolean e2 = ue1Var.e();
            ue1Var.m();
            if (e2 && ue1Var.f(8) > 127) {
                dog.f("Av1Config", "Excessive obu_size");
                return new sc0(i, a);
            }
            int f5 = ue1Var.f(3);
            ue1Var.m();
            if (ue1Var.e()) {
                dog.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new sc0(i, a);
            }
            if (ue1Var.e()) {
                dog.f("Av1Config", "Unsupported timing_info_present_flag");
                return new sc0(i, a);
            }
            if (ue1Var.e()) {
                dog.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new sc0(i, a);
            }
            int f6 = ue1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                ue1Var.n(12);
                if (ue1Var.f(5) > 7) {
                    ue1Var.m();
                }
            }
            int f7 = ue1Var.f(4);
            int f8 = ue1Var.f(4);
            ue1Var.n(f7 + 1);
            ue1Var.n(f8 + 1);
            if (ue1Var.e()) {
                ue1Var.n(7);
            }
            ue1Var.n(7);
            boolean e3 = ue1Var.e();
            if (e3) {
                ue1Var.n(2);
            }
            if ((ue1Var.e() ? 2 : ue1Var.f(1)) > 0 && !ue1Var.e()) {
                ue1Var.n(1);
            }
            if (e3) {
                ue1Var.n(3);
            }
            ue1Var.n(3);
            boolean e4 = ue1Var.e();
            if (f5 == 2 && e4) {
                ue1Var.m();
            }
            if (f5 != 1 && ue1Var.e()) {
                z = true;
            }
            if (!ue1Var.e()) {
                return new sc0(i, a);
            }
            int f9 = ue1Var.f(8);
            int f10 = ue1Var.f(8);
            return new sc0(i, nl2.i(f9), ((z || f9 != 1 || f10 != 13 || ue1Var.f(8) != 0) ? ue1Var.f(1) : 1) == 1 ? 1 : 2, nl2.j(f10), a);
        } catch (RuntimeException e5) {
            throw u18.a("Error parsing AV1 config", e5);
        }
    }

    public sc0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
