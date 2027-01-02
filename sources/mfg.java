// default package

import j$.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mfg implements yh0 {
    public final a35 a;
    public final vp b;
    public hk5 c;
    public Set d;
    public boolean e;
    public final /* synthetic */ j35 f;

    public mfg(j35 j35Var, a35 a35Var, vp vpVar) {
        Objects.requireNonNull(j35Var);
        this.f = j35Var;
        this.c = null;
        this.d = null;
        this.e = false;
        this.a = a35Var;
        this.b = vpVar;
    }

    @Override // yh0
    public final void a(ks2 ks2Var) {
        this.f.y.post(new qt4((Object) this, (Object) ks2Var, false, (byte) 15));
    }

    public final void b(ks2 ks2Var) {
        kfg kfgVar = (kfg) this.f.s.get(this.b);
        if (kfgVar != null) {
            kfgVar.k(ks2Var);
        }
    }
}
