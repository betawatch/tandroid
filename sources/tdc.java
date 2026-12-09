// default package

import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tdc {
    public final bc0 a;
    public final String b;
    public final z54 c;
    public final kbc d;
    public final udc e;

    public tdc(bc0 bc0Var, String str, z54 z54Var, kbc kbcVar, udc udcVar) {
        this.a = bc0Var;
        this.b = str;
        this.c = z54Var;
        this.d = kbcVar;
        this.e = udcVar;
    }

    public final void a(xa0 xa0Var, vdc vdcVar) {
        kbc kbcVar = this.d;
        if (kbcVar == null) {
            c9d.i("Null transformer");
            return;
        }
        udc udcVar = this.e;
        bf3 bf3Var = udcVar.c;
        bc0 b = this.a.b(xa0Var.c);
        ya0 ya0Var = new ya0();
        ya0Var.h = new HashMap();
        ya0Var.f = Long.valueOf(udcVar.a.d());
        ya0Var.g = Long.valueOf(udcVar.b.d());
        ya0Var.a = this.b;
        ya0Var.e = new v54(this.c, (byte[]) kbcVar.apply(xa0Var.b));
        ya0Var.c = xa0Var.a;
        rb0 rb0Var = xa0Var.d;
        if (rb0Var != null) {
            ya0Var.d = rb0Var.a;
        }
        bf3Var.b.execute(new np1(bf3Var, b, vdcVar, ya0Var.b(), (byte) 12));
    }
}
