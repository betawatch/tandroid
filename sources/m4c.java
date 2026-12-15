// default package

import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum m4c extends a7c {
    public m4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            k4cVar.e();
            k4cVar.a(a7c.w);
            return;
        }
        if (ul1Var.o() && k4cVar.o != null) {
            String str = "</" + k4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                e4c d = k4cVar.d(false);
                String str2 = k4cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                k4cVar.i = d;
                k4cVar.k();
                ul1Var.q();
                k4cVar.c = a7c.a;
                return;
            }
        }
        k4cVar.h("<");
        k4cVar.c = a7c.c;
    }
}
