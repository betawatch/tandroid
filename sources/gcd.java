// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gcd implements qg0 {
    public final s25 a;
    public final go b;
    public wl5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ c35 f;

    public gcd(c35 c35Var, s25 s25Var, go goVar) {
        Objects.requireNonNull(c35Var);
        this.f = c35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = s25Var;
        this.b = goVar;
    }

    @Override // qg0
    public final void a(zt2 zt2Var) {
        this.f.y.post(new ewd((Object) this, (Object) zt2Var, false, (byte) 12));
    }

    public final void b(zt2 zt2Var) {
        ecd ecdVar = (ecd) this.f.s.get(this.b);
        if (ecdVar != null) {
            ecdVar.k(zt2Var);
        }
    }
}
