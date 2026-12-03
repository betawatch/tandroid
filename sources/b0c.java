// default package

import java.util.Locale;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum b0c extends p2c {
    public b0c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.m('/')) {
            zzbVar.e();
            zzbVar.a(p2c.w);
            return;
        }
        if (jl1Var.o() && zzbVar.o != null) {
            String str = "</" + zzbVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (jl1Var.p(lowerCase) <= -1 && jl1Var.p(upperCase) <= -1) {
                uzb d = zzbVar.d(false);
                String str2 = zzbVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                zzbVar.i = d;
                zzbVar.k();
                jl1Var.q();
                zzbVar.c = p2c.a;
                return;
            }
        }
        zzbVar.h("<");
        zzbVar.c = p2c.c;
    }
}
