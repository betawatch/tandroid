// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fcd implements qg0 {
    public final t25 a;
    public final go b;
    public xl5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ d35 f;

    public fcd(d35 d35Var, t25 t25Var, go goVar) {
        Objects.requireNonNull(d35Var);
        this.f = d35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = t25Var;
        this.b = goVar;
    }

    @Override // qg0
    public final void a(zt2 zt2Var) {
        this.f.y.post(new dwd((Object) this, (Object) zt2Var, false, (byte) 12));
    }

    public final void b(zt2 zt2Var) {
        dcd dcdVar = (dcd) this.f.s.get(this.b);
        if (dcdVar != null) {
            dcdVar.k(zt2Var);
        }
    }
}
