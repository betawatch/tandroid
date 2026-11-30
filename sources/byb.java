// default package

import java.util.Locale;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum byb extends p0c {
    public byb() {
        super("RcdataLessthanSign", 10);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.m('/')) {
            zxbVar.e();
            zxbVar.a(p0c.w);
            return;
        }
        if (kk1Var.o() && zxbVar.o != null) {
            String str = "</" + zxbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (kk1Var.p(lowerCase) <= -1 && kk1Var.p(upperCase) <= -1) {
                uxb d = zxbVar.d(false);
                String str2 = zxbVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                zxbVar.i = d;
                zxbVar.k();
                kk1Var.q();
                zxbVar.c = p0c.a;
                return;
            }
        }
        zxbVar.h("<");
        zxbVar.c = p0c.c;
    }
}
