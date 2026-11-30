// default package

import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum uwb extends izb {
    public uwb() {
        super("RcdataLessthanSign", 10);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.m('/')) {
            swbVar.e();
            swbVar.a(izb.w);
            return;
        }
        if (kk1Var.o() && swbVar.o != null) {
            String str = "</" + swbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (kk1Var.p(lowerCase) <= -1 && kk1Var.p(upperCase) <= -1) {
                nwb d = swbVar.d(false);
                String str2 = swbVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                swbVar.i = d;
                swbVar.k();
                kk1Var.q();
                swbVar.c = izb.a;
                return;
            }
        }
        swbVar.h("<");
        swbVar.c = izb.c;
    }
}
