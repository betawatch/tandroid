// default package

import java.util.Locale;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
