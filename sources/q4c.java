// default package

import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum q4c extends e7c {
    public q4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            o4cVar.e();
            o4cVar.a(e7c.w);
            return;
        }
        if (ul1Var.o() && o4cVar.o != null) {
            String str = "</" + o4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                i4c d = o4cVar.d(false);
                String str2 = o4cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                o4cVar.i = d;
                o4cVar.k();
                ul1Var.q();
                o4cVar.c = e7c.a;
                return;
            }
        }
        o4cVar.h("<");
        o4cVar.c = e7c.c;
    }
}
