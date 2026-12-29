// default package

import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum ise extends wue {
    public ise() {
        super("RcdataLessthanSign", 10);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.m('/')) {
            gseVar.e();
            gseVar.a(wue.w);
            return;
        }
        if (yl1Var.o() && gseVar.o != null) {
            String str = "</" + gseVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (yl1Var.p(lowerCase) <= -1 && yl1Var.p(upperCase) <= -1) {
                bse d = gseVar.d(false);
                String str2 = gseVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                gseVar.i = d;
                gseVar.k();
                yl1Var.q();
                gseVar.c = wue.a;
                return;
            }
        }
        gseVar.h("<");
        gseVar.c = wue.c;
    }
}
