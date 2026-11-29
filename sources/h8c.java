// default package

import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h8c {
    public final tb0 a;
    public final String b;
    public final s44 c;
    public final z5c d;
    public final i8c e;

    public h8c(tb0 tb0Var, String str, s44 s44Var, z5c z5cVar, i8c i8cVar) {
        this.a = tb0Var;
        this.b = str;
        this.c = s44Var;
        this.d = z5cVar;
        this.e = i8cVar;
    }

    public final void a(pa0 pa0Var, j8c j8cVar) {
        z5c z5cVar = this.d;
        if (z5cVar == null) {
            w3d.j("Null transformer");
            return;
        }
        i8c i8cVar = this.e;
        zd3 zd3Var = i8cVar.c;
        tb0 b = this.a.b(pa0Var.c);
        qa0 qa0Var = new qa0();
        qa0Var.h = new HashMap();
        qa0Var.f = Long.valueOf(i8cVar.a.e());
        qa0Var.g = Long.valueOf(i8cVar.b.e());
        qa0Var.a = this.b;
        qa0Var.e = new o44(this.c, (byte[]) z5cVar.apply(pa0Var.b));
        qa0Var.c = pa0Var.a;
        jb0 jb0Var = pa0Var.d;
        if (jb0Var != null) {
            qa0Var.d = jb0Var.a;
        }
        zd3Var.b.execute(new bp1(zd3Var, b, j8cVar, qa0Var.b(), (byte) 12));
    }
}
