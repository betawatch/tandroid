// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cbd implements fg0 {
    public final v15 a;
    public final ho b;
    public zk5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ e25 f;

    public cbd(e25 e25Var, v15 v15Var, ho hoVar) {
        Objects.requireNonNull(e25Var);
        this.f = e25Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = v15Var;
        this.b = hoVar;
    }

    @Override // fg0
    public final void a(gt2 gt2Var) {
        this.f.y.post(new avd((Object) this, (Object) gt2Var, false, (byte) 12));
    }

    public final void b(gt2 gt2Var) {
        abd abdVar = (abd) this.f.s.get(this.b);
        if (abdVar != null) {
            abdVar.k(gt2Var);
        }
    }
}
