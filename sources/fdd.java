// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fdd implements dh0 {
    public final n35 a;
    public final to b;
    public rm5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ x35 f;

    public fdd(x35 x35Var, n35 n35Var, to toVar) {
        Objects.requireNonNull(x35Var);
        this.f = x35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = n35Var;
        this.b = toVar;
    }

    @Override // dh0
    public final void a(ru2 ru2Var) {
        this.f.y.post(new dxd((Object) this, (Object) ru2Var, false, (byte) 12));
    }

    public final void b(ru2 ru2Var) {
        ddd dddVar = (ddd) this.f.s.get(this.b);
        if (dddVar != null) {
            dddVar.k(ru2Var);
        }
    }
}
