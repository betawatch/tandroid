// default package

import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ncf {
    public final qc0 a;
    public final String b;
    public final y44 c;
    public final q9f d;
    public final ocf e;

    public ncf(qc0 qc0Var, String str, y44 y44Var, q9f q9fVar, ocf ocfVar) {
        this.a = qc0Var;
        this.b = str;
        this.c = y44Var;
        this.d = q9fVar;
        this.e = ocfVar;
    }

    public final void a(mb0 mb0Var, pcf pcfVar) {
        q9f q9fVar = this.d;
        if (q9fVar == null) {
            scg.i("Null transformer");
            return;
        }
        ocf ocfVar = this.e;
        td3 td3Var = ocfVar.c;
        qc0 b = this.a.b(mb0Var.c);
        nb0 nb0Var = new nb0();
        nb0Var.h = new HashMap();
        nb0Var.f = Long.valueOf(ocfVar.a.a());
        nb0Var.g = Long.valueOf(ocfVar.b.a());
        nb0Var.a = this.b;
        nb0Var.e = new r44(this.c, (byte[]) q9fVar.apply(mb0Var.b));
        nb0Var.c = mb0Var.a;
        gc0 gc0Var = mb0Var.d;
        if (gc0Var != null) {
            nb0Var.d = gc0Var.a;
        }
        td3Var.b.execute(new wo1(td3Var, b, pcfVar, nb0Var.b(), (byte) 12));
    }
}
