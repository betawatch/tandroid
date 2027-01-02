// default package

import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum i1f extends w3f {
    public i1f() {
        super("RcdataLessthanSign", 10);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.m('/')) {
            g1fVar.e();
            g1fVar.a(w3f.w);
            return;
        }
        if (yk1Var.o() && g1fVar.o != null) {
            String str = "</" + g1fVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (yk1Var.p(lowerCase) <= -1 && yk1Var.p(upperCase) <= -1) {
                b1f d = g1fVar.d(false);
                String str2 = g1fVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                g1fVar.i = d;
                g1fVar.k();
                yk1Var.q();
                g1fVar.c = w3f.a;
                return;
            }
        }
        g1fVar.h("<");
        g1fVar.c = w3f.c;
    }
}
