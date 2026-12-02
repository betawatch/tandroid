// default package

import java.util.Locale;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum c0c extends q2c {
    public c0c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.w);
            return;
        }
        if (jl1Var.o() && a0cVar.o != null) {
            String str = "</" + a0cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (jl1Var.p(lowerCase) <= -1 && jl1Var.p(upperCase) <= -1) {
                vzb d = a0cVar.d(false);
                String str2 = a0cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                a0cVar.i = d;
                a0cVar.k();
                jl1Var.q();
                a0cVar.c = q2c.a;
                return;
            }
        }
        a0cVar.h("<");
        a0cVar.c = q2c.c;
    }
}
