// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qhd implements ph0 {
    public final b65 a;
    public final hp b;
    public ip5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ l65 f;

    public qhd(l65 l65Var, b65 b65Var, hp hpVar) {
        Objects.requireNonNull(l65Var);
        this.f = l65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = b65Var;
        this.b = hpVar;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        this.f.y.post(new p1e((Object) this, (Object) mv2Var, false, (byte) 12));
    }

    public final void b(mv2 mv2Var) {
        ohd ohdVar = (ohd) this.f.s.get(this.b);
        if (ohdVar != null) {
            ohdVar.k(mv2Var);
        }
    }
}
