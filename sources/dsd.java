// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class dsd implements bi0 {
    public final oa5 a;
    public final ip b;
    public au5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ za5 f;

    public dsd(za5 za5Var, oa5 oa5Var, ip ipVar) {
        Objects.requireNonNull(za5Var);
        this.f = za5Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = oa5Var;
        this.b = ipVar;
    }

    @Override // bi0
    public final void a(sw2 sw2Var) {
        this.f.y.post(new a15((Object) this, (Object) sw2Var, false, (byte) 15));
    }

    public final void b(sw2 sw2Var) {
        bsd bsdVar = (bsd) this.f.s.get(this.b);
        if (bsdVar != null) {
            bsdVar.k(sw2Var);
        }
    }
}
