// default package

import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum hpe extends vre {
    public hpe() {
        super("RcdataLessthanSign", 10);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.m('/')) {
            fpeVar.e();
            fpeVar.a(vre.w);
            return;
        }
        if (xl1Var.o() && fpeVar.o != null) {
            String str = "</" + fpeVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (xl1Var.p(lowerCase) <= -1 && xl1Var.p(upperCase) <= -1) {
                ape d = fpeVar.d(false);
                String str2 = fpeVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                fpeVar.i = d;
                fpeVar.k();
                xl1Var.q();
                fpeVar.c = vre.a;
                return;
            }
        }
        fpeVar.h("<");
        fpeVar.c = vre.c;
    }
}
