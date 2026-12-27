// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i13 implements nbg {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public i13() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (nbg) this.c;
                if (obj == ju7.e) {
                    obj = qz6.n("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return qz6.n("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // nbg
    public final Object zza() {
        nbg nbgVar = (nbg) this.c;
        ju7 ju7Var = ju7.e;
        if (nbgVar != ju7Var) {
            synchronized (this) {
                if (((nbg) this.c) != ju7Var) {
                    Object zza = ((nbg) this.c).zza();
                    this.b = zza;
                    this.c = ju7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ i13(byte b) {
        this.a = b;
    }
}
