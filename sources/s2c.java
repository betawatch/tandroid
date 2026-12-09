// default package

import java.util.Locale;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum s2c extends g5c {
    public s2c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            q2cVar.e();
            q2cVar.a(g5c.w);
            return;
        }
        if (ul1Var.o() && q2cVar.o != null) {
            String str = "</" + q2cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                l2c d = q2cVar.d(false);
                String str2 = q2cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                q2cVar.i = d;
                q2cVar.k();
                ul1Var.q();
                q2cVar.c = g5c.a;
                return;
            }
        }
        q2cVar.h("<");
        q2cVar.c = g5c.c;
    }
}
