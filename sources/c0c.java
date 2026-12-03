// default package

import java.util.Locale;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum c0c extends q2c {
    public c0c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.w);
            return;
        }
        if (kl1Var.o() && a0cVar.o != null) {
            String str = "</" + a0cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (kl1Var.p(lowerCase) <= -1 && kl1Var.p(upperCase) <= -1) {
                uzb d = a0cVar.d(false);
                String str2 = a0cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                a0cVar.i = d;
                a0cVar.k();
                kl1Var.q();
                a0cVar.c = q2c.a;
                return;
            }
        }
        a0cVar.h("<");
        a0cVar.c = q2c.c;
    }
}
