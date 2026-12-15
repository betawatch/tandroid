// default package

import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum o4c extends c7c {
    public o4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            m4cVar.e();
            m4cVar.a(c7c.w);
            return;
        }
        if (ul1Var.o() && m4cVar.o != null) {
            String str = "</" + m4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                g4c d = m4cVar.d(false);
                String str2 = m4cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                m4cVar.i = d;
                m4cVar.k();
                ul1Var.q();
                m4cVar.c = c7c.a;
                return;
            }
        }
        m4cVar.h("<");
        m4cVar.c = c7c.c;
    }
}
