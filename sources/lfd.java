// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lfd implements ph0 {
    public final h55 a;
    public final gp b;
    public io5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ q55 f;

    public lfd(q55 q55Var, h55 h55Var, gp gpVar) {
        Objects.requireNonNull(q55Var);
        this.f = q55Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = h55Var;
        this.b = gpVar;
    }

    @Override // ph0
    public final void a(av2 av2Var) {
        this.f.y.post(new jzd((Object) this, (Object) av2Var, false, (byte) 12));
    }

    public final void b(av2 av2Var) {
        jfd jfdVar = (jfd) this.f.s.get(this.b);
        if (jfdVar != null) {
            jfdVar.k(av2Var);
        }
    }
}
