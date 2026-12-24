// default package

import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hic {
    public final cc0 a;
    public final String b;
    public final m64 c;
    public final xfc d;
    public final iic e;

    public hic(cc0 cc0Var, String str, m64 m64Var, xfc xfcVar, iic iicVar) {
        this.a = cc0Var;
        this.b = str;
        this.c = m64Var;
        this.d = xfcVar;
        this.e = iicVar;
    }

    public final void a(ya0 ya0Var, jic jicVar) {
        xfc xfcVar = this.d;
        if (xfcVar == null) {
            hed.e("Null transformer");
            return;
        }
        iic iicVar = this.e;
        jf3 jf3Var = iicVar.c;
        cc0 b = this.a.b(ya0Var.c);
        za0 za0Var = new za0();
        za0Var.h = new HashMap();
        za0Var.f = Long.valueOf(iicVar.a.d());
        za0Var.g = Long.valueOf(iicVar.b.d());
        za0Var.a = this.b;
        za0Var.e = new i64(this.c, (byte[]) xfcVar.apply(ya0Var.b));
        za0Var.c = ya0Var.a;
        sb0 sb0Var = ya0Var.d;
        if (sb0Var != null) {
            za0Var.d = sb0Var.a;
        }
        jf3Var.b.execute(new hp1(jf3Var, b, jicVar, za0Var.b(), (byte) 12));
    }
}
