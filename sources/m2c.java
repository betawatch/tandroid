// default package

import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public enum m2c extends a5c {
    public m2c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // a5c
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.m('/')) {
            k2cVar.e();
            k2cVar.a(a5c.w);
            return;
        }
        if (rl1Var.o() && k2cVar.o != null) {
            String str = "</" + k2cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (rl1Var.p(lowerCase) <= -1 && rl1Var.p(upperCase) <= -1) {
                f2c d = k2cVar.d(false);
                String str2 = k2cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                k2cVar.i = d;
                k2cVar.k();
                rl1Var.q();
                k2cVar.c = a5c.a;
                return;
            }
        }
        k2cVar.h("<");
        k2cVar.c = a5c.c;
    }
}
