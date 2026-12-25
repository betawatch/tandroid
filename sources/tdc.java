// default package

import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum tdc extends hgc {
    public tdc() {
        super("RcdataLessthanSign", 10);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.m('/')) {
            rdcVar.e();
            rdcVar.a(hgc.w);
            return;
        }
        if (mn1Var.o() && rdcVar.o != null) {
            String str = "</" + rdcVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (mn1Var.p(lowerCase) <= -1 && mn1Var.p(upperCase) <= -1) {
                mdc d = rdcVar.d(false);
                String str2 = rdcVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                rdcVar.i = d;
                rdcVar.k();
                mn1Var.q();
                rdcVar.c = hgc.a;
                return;
            }
        }
        rdcVar.h("<");
        rdcVar.c = hgc.c;
    }
}
