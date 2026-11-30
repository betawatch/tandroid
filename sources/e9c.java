// default package

import java.util.HashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e9c {
    public final ta0 a;
    public final String b;
    public final z34 c;
    public final w6c d;
    public final f9c e;

    public e9c(ta0 ta0Var, String str, z34 z34Var, w6c w6cVar, f9c f9cVar) {
        this.a = ta0Var;
        this.b = str;
        this.c = z34Var;
        this.d = w6cVar;
        this.e = f9cVar;
    }

    public final void a(p90 p90Var, g9c g9cVar) {
        w6c w6cVar = this.d;
        if (w6cVar == null) {
            p4d.j("Null transformer");
            return;
        }
        f9c f9cVar = this.e;
        dd3 dd3Var = f9cVar.c;
        ta0 b = this.a.b(p90Var.c);
        q90 q90Var = new q90();
        q90Var.h = new HashMap();
        q90Var.f = Long.valueOf(f9cVar.a.e());
        q90Var.g = Long.valueOf(f9cVar.b.e());
        q90Var.a = this.b;
        q90Var.e = new v34(this.c, (byte[]) w6cVar.apply(p90Var.b));
        q90Var.c = p90Var.a;
        ja0 ja0Var = p90Var.d;
        if (ja0Var != null) {
            q90Var.d = ja0Var.a;
        }
        dd3Var.b.execute(new co1(dd3Var, b, g9cVar, q90Var.b(), (byte) 12));
    }
}
