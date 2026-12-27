// default package

import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum uwd extends izd {
    public uwd() {
        super("RcdataLessthanSign", 10);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        if (hn1Var.m('/')) {
            swdVar.e();
            swdVar.a(izd.w);
            return;
        }
        if (hn1Var.o() && swdVar.o != null) {
            String str = "</" + swdVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (hn1Var.p(lowerCase) <= -1 && hn1Var.p(upperCase) <= -1) {
                nwd d = swdVar.d(false);
                String str2 = swdVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                swdVar.i = d;
                swdVar.k();
                hn1Var.q();
                swdVar.c = izd.a;
                return;
            }
        }
        swdVar.h("<");
        swdVar.c = izd.c;
    }
}
