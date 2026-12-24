// default package

import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        StringBuilder k = xyb.k(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str = ayc.a;
        Locale locale = Locale.US;
        k.append(String.format(locale, "%02d", objArr));
        k.append(z ? "H" : "M");
        k.append(".");
        k.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return k.toString();
    }

    public static qd0 b(byte[] bArr) {
        try {
            dh1 dh1Var = new dh1(bArr.length, bArr);
            dh1Var.m();
            int f = dh1Var.f(7);
            if (f != 1) {
                j3e.g("Av1Config", "Unsupported av1C version: " + f);
                return null;
            }
            int f2 = dh1Var.f(3);
            int f3 = dh1Var.f(5);
            boolean e = dh1Var.e();
            int i = dh1Var.e() ? dh1Var.e() ? 12 : 10 : 8;
            dh1Var.n(13);
            String a = a(f2, f3, i, e);
            if (dh1Var.b() <= 0) {
                return new qd0(i, a);
            }
            dh1Var.m();
            int f4 = dh1Var.f(4);
            if (f4 != 1) {
                j3e.f("Av1Config", "Unsupported obu_type: " + f4);
                return new qd0(i, a);
            }
            if (dh1Var.e()) {
                j3e.f("Av1Config", "Unsupported obu_extension_flag");
                return new qd0(i, a);
            }
            boolean e2 = dh1Var.e();
            dh1Var.m();
            if (e2 && dh1Var.f(8) > 127) {
                j3e.f("Av1Config", "Excessive obu_size");
                return new qd0(i, a);
            }
            int f5 = dh1Var.f(3);
            dh1Var.m();
            if (dh1Var.e()) {
                j3e.f("Av1Config", "Unsupported reduced_still_picture_header");
                return new qd0(i, a);
            }
            if (dh1Var.e()) {
                j3e.f("Av1Config", "Unsupported timing_info_present_flag");
                return new qd0(i, a);
            }
            if (dh1Var.e()) {
                j3e.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                return new qd0(i, a);
            }
            int f6 = dh1Var.f(5);
            boolean z = false;
            for (int i2 = 0; i2 <= f6; i2++) {
                dh1Var.n(12);
                if (dh1Var.f(5) > 7) {
                    dh1Var.m();
                }
            }
            int f7 = dh1Var.f(4);
            int f8 = dh1Var.f(4);
            dh1Var.n(f7 + 1);
            dh1Var.n(f8 + 1);
            if (dh1Var.e()) {
                dh1Var.n(7);
            }
            dh1Var.n(7);
            boolean e3 = dh1Var.e();
            if (e3) {
                dh1Var.n(2);
            }
            if ((dh1Var.e() ? 2 : dh1Var.f(1)) > 0 && !dh1Var.e()) {
                dh1Var.n(1);
            }
            if (e3) {
                dh1Var.n(3);
            }
            dh1Var.n(3);
            boolean e4 = dh1Var.e();
            if (f5 == 2 && e4) {
                dh1Var.m();
            }
            if (f5 != 1 && dh1Var.e()) {
                z = true;
            }
            if (!dh1Var.e()) {
                return new qd0(i, a);
            }
            int f9 = dh1Var.f(8);
            int f10 = dh1Var.f(8);
            return new qd0(i, tq2.i(f9), ((z || f9 != 1 || f10 != 13 || dh1Var.f(8) != 0) ? dh1Var.f(1) : 1) == 1 ? 1 : 2, tq2.j(f10), a);
        } catch (RuntimeException e5) {
            throw bf8.a("Error parsing AV1 config", e5);
        }
    }

    public qd0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
