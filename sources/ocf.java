// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ocf {
    public final pc0 a;
    public final String b;
    public final g34 c;
    public final r9f d;
    public final pcf e;

    public ocf(pc0 pc0Var, String str, g34 g34Var, r9f r9fVar, pcf pcfVar) {
        this.a = pc0Var;
        this.b = str;
        this.c = g34Var;
        this.d = r9fVar;
        this.e = pcfVar;
    }

    public final void a(lb0 lb0Var, qcf qcfVar) {
        r9f r9fVar = this.d;
        if (r9fVar == null) {
            tag.j("Null transformer");
            return;
        }
        pcf pcfVar = this.e;
        pc3 pc3Var = pcfVar.c;
        pc0 b = this.a.b(lb0Var.c);
        mb0 mb0Var = new mb0();
        mb0Var.h = new HashMap();
        mb0Var.f = Long.valueOf(pcfVar.a.a());
        mb0Var.g = Long.valueOf(pcfVar.b.a());
        mb0Var.a = this.b;
        mb0Var.e = new z24(this.c, (byte[]) r9fVar.apply(lb0Var.b));
        mb0Var.c = lb0Var.a;
        fc0 fc0Var = lb0Var.d;
        if (fc0Var != null) {
            mb0Var.d = fc0Var.a;
        }
        pc3Var.b.execute(new po1(pc3Var, b, qcfVar, mb0Var.b(), (byte) 12));
    }
}
