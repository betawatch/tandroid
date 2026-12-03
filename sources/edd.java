// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class edd implements eh0 {
    public final o35 a;
    public final uo b;
    public sm5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ y35 f;

    public edd(y35 y35Var, o35 o35Var, uo uoVar) {
        Objects.requireNonNull(y35Var);
        this.f = y35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = o35Var;
        this.b = uoVar;
    }

    @Override // eh0
    public final void a(su2 su2Var) {
        this.f.y.post(new cxd((Object) this, (Object) su2Var, false, (byte) 12));
    }

    public final void b(su2 su2Var) {
        cdd cddVar = (cdd) this.f.s.get(this.b);
        if (cddVar != null) {
            cddVar.k(su2Var);
        }
    }
}
