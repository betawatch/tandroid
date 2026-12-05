// default package

import java.util.Locale;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum r1c extends f4c {
    public r1c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.m('/')) {
            p1cVar.e();
            p1cVar.a(f4c.w);
            return;
        }
        if (jl1Var.o() && p1cVar.o != null) {
            String str = "</" + p1cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (jl1Var.p(lowerCase) <= -1 && jl1Var.p(upperCase) <= -1) {
                k1c d = p1cVar.d(false);
                String str2 = p1cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                p1cVar.i = d;
                p1cVar.k();
                jl1Var.q();
                p1cVar.c = f4c.a;
                return;
            }
        }
        p1cVar.h("<");
        p1cVar.c = f4c.c;
    }
}
