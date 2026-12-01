// default package

import java.util.Locale;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum hzb extends v1c {
    public hzb() {
        super("RcdataLessthanSign", 10);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.m('/')) {
            fzbVar.e();
            fzbVar.a(v1c.w);
            return;
        }
        if (wk1Var.o() && fzbVar.o != null) {
            String str = "</" + fzbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (wk1Var.p(lowerCase) <= -1 && wk1Var.p(upperCase) <= -1) {
                azb d = fzbVar.d(false);
                String str2 = fzbVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                fzbVar.i = d;
                fzbVar.k();
                wk1Var.q();
                fzbVar.c = v1c.a;
                return;
            }
        }
        fzbVar.h("<");
        fzbVar.c = v1c.c;
    }
}
