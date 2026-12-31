// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qfg implements zh0 {
    public final w45 a;
    public final vp b;
    public fm5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ f55 f;

    public qfg(f55 f55Var, w45 w45Var, vp vpVar) {
        Objects.requireNonNull(f55Var);
        this.f = f55Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = w45Var;
        this.b = vpVar;
    }

    @Override // zh0
    public final void a(gt2 gt2Var) {
        this.f.y.post(new kv4((Object) this, (Object) gt2Var, false, (byte) 15));
    }

    public final void b(gt2 gt2Var) {
        ofg ofgVar = (ofg) this.f.s.get(this.b);
        if (ofgVar != null) {
            ofgVar.k(gt2Var);
        }
    }
}
