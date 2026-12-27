// default package

import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum gyd extends u0e {
    public gyd() {
        super("RcdataLessthanSign", 10);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.m('/')) {
            eydVar.e();
            eydVar.a(u0e.w);
            return;
        }
        if (in1Var.o() && eydVar.o != null) {
            String str = "</" + eydVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (in1Var.p(lowerCase) <= -1 && in1Var.p(upperCase) <= -1) {
                zxd d = eydVar.d(false);
                String str2 = eydVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                eydVar.i = d;
                eydVar.k();
                in1Var.q();
                eydVar.c = u0e.a;
                return;
            }
        }
        eydVar.h("<");
        eydVar.c = u0e.c;
    }
}
