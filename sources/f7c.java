// default package

import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum f7c extends t9c {
    public f7c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.m('/')) {
            d7cVar.e();
            d7cVar.a(t9c.w);
            return;
        }
        if (rl1Var.o() && d7cVar.o != null) {
            String str = "</" + d7cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (rl1Var.p(lowerCase) <= -1 && rl1Var.p(upperCase) <= -1) {
                y6c d = d7cVar.d(false);
                String str2 = d7cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                d7cVar.i = d;
                d7cVar.k();
                rl1Var.q();
                d7cVar.c = t9c.a;
                return;
            }
        }
        d7cVar.h("<");
        d7cVar.c = t9c.c;
    }
}
