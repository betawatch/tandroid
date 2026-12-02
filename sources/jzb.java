// default package

import java.util.Locale;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum jzb extends x1c {
    public jzb() {
        super("RcdataLessthanSign", 10);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.m('/')) {
            hzbVar.e();
            hzbVar.a(x1c.w);
            return;
        }
        if (wk1Var.o() && hzbVar.o != null) {
            String str = "</" + hzbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (wk1Var.p(lowerCase) <= -1 && wk1Var.p(upperCase) <= -1) {
                czb d = hzbVar.d(false);
                String str2 = hzbVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                hzbVar.i = d;
                hzbVar.k();
                wk1Var.q();
                hzbVar.c = x1c.a;
                return;
            }
        }
        hzbVar.h("<");
        hzbVar.c = x1c.c;
    }
}
