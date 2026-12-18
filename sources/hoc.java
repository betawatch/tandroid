// default package

import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hoc {
    public final nc0 a;
    public final String b;
    public final k94 c;
    public final tlc d;
    public final ioc e;

    public hoc(nc0 nc0Var, String str, k94 k94Var, tlc tlcVar, ioc iocVar) {
        this.a = nc0Var;
        this.b = str;
        this.c = k94Var;
        this.d = tlcVar;
        this.e = iocVar;
    }

    public final void a(jb0 jb0Var, joc jocVar) {
        tlc tlcVar = this.d;
        if (tlcVar == null) {
            ild.c("Null transformer");
            return;
        }
        ioc iocVar = this.e;
        jh3 jh3Var = iocVar.c;
        nc0 b = this.a.b(jb0Var.c);
        kb0 kb0Var = new kb0();
        kb0Var.h = new HashMap();
        kb0Var.f = Long.valueOf(iocVar.a.u());
        kb0Var.g = Long.valueOf(iocVar.b.u());
        kb0Var.a = this.b;
        kb0Var.e = new d94(this.c, (byte[]) tlcVar.apply(jb0Var.b));
        kb0Var.c = jb0Var.a;
        dc0 dc0Var = jb0Var.d;
        if (dc0Var != null) {
            kb0Var.d = dc0Var.a;
        }
        jh3Var.b.execute(new eq1((Object) jh3Var, (Object) b, (Object) jocVar, (Object) kb0Var.b(), (byte) 12));
    }
}
