// default package

import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum f4c extends t6c {
    public f4c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.m('/')) {
            d4cVar.e();
            d4cVar.a(t6c.w);
            return;
        }
        if (ul1Var.o() && d4cVar.o != null) {
            String str = "</" + d4cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (ul1Var.p(lowerCase) <= -1 && ul1Var.p(upperCase) <= -1) {
                x3c d = d4cVar.d(false);
                String str2 = d4cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                d4cVar.i = d;
                d4cVar.k();
                ul1Var.q();
                d4cVar.c = t6c.a;
                return;
            }
        }
        d4cVar.h("<");
        d4cVar.c = t6c.c;
    }
}
