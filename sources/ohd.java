// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ohd implements ph0 {
    public final z55 a;
    public final hp b;
    public gp5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ j65 f;

    public ohd(j65 j65Var, z55 z55Var, hp hpVar) {
        Objects.requireNonNull(j65Var);
        this.f = j65Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = z55Var;
        this.b = hpVar;
    }

    @Override // ph0
    public final void a(mv2 mv2Var) {
        this.f.y.post(new n1e((Object) this, (Object) mv2Var, false, (byte) 12));
    }

    public final void b(mv2 mv2Var) {
        mhd mhdVar = (mhd) this.f.s.get(this.b);
        if (mhdVar != null) {
            mhdVar.k(mv2Var);
        }
    }
}
