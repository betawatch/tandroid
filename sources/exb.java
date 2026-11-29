// default package

import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum exb extends szb {
    public exb() {
        super("RcdataLessthanSign", 10);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.m('/')) {
            cxbVar.e();
            cxbVar.a(szb.w);
            return;
        }
        if (il1Var.o() && cxbVar.o != null) {
            String str = "</" + cxbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (il1Var.p(lowerCase) <= -1 && il1Var.p(upperCase) <= -1) {
                xwb d = cxbVar.d(false);
                String str2 = cxbVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                cxbVar.i = d;
                cxbVar.k();
                il1Var.q();
                cxbVar.c = szb.a;
                return;
            }
        }
        cxbVar.h("<");
        cxbVar.c = szb.c;
    }
}
