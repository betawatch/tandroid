// default package

import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum dfc extends rhc {
    public dfc() {
        super("RcdataLessthanSign", 10);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.m('/')) {
            bfcVar.e();
            bfcVar.a(rhc.w);
            return;
        }
        if (on1Var.o() && bfcVar.o != null) {
            String str = "</" + bfcVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (on1Var.p(lowerCase) <= -1 && on1Var.p(upperCase) <= -1) {
                wec d = bfcVar.d(false);
                String str2 = bfcVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                bfcVar.i = d;
                bfcVar.k();
                on1Var.q();
                bfcVar.c = rhc.a;
                return;
            }
        }
        bfcVar.h("<");
        bfcVar.c = rhc.c;
    }
}
