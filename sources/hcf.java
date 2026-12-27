// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hcf implements yi0 {
    public final rb5 a;
    public final gq b;
    public wu5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ ac5 f;

    public hcf(ac5 ac5Var, rb5 rb5Var, gq gqVar) {
        Objects.requireNonNull(ac5Var);
        this.f = ac5Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = rb5Var;
        this.b = gqVar;
    }

    @Override // yi0
    public final void a(mx2 mx2Var) {
        this.f.y.post(new y15((Object) this, (Object) mx2Var, false, (byte) 15));
    }

    public final void b(mx2 mx2Var) {
        fcf fcfVar = (fcf) this.f.s.get(this.b);
        if (fcfVar != null) {
            fcfVar.k(mx2Var);
        }
    }
}
