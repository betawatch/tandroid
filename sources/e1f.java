// default package

import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum e1f extends s3f {
    public e1f() {
        super("RcdataLessthanSign", 10);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.m('/')) {
            c1fVar.e();
            c1fVar.a(s3f.w);
            return;
        }
        if (fl1Var.o() && c1fVar.o != null) {
            String str = "</" + c1fVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (fl1Var.p(lowerCase) <= -1 && fl1Var.p(upperCase) <= -1) {
                x0f d = c1fVar.d(false);
                String str2 = c1fVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                c1fVar.i = d;
                c1fVar.k();
                fl1Var.q();
                c1fVar.c = s3f.a;
                return;
            }
        }
        c1fVar.h("<");
        c1fVar.c = s3f.c;
    }
}
