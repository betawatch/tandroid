// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h13 implements y9g {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public h13() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (y9g) this.c;
                if (obj == vt7.e) {
                    obj = cz6.n("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return cz6.n("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // y9g
    public final Object zza() {
        y9g y9gVar = (y9g) this.c;
        vt7 vt7Var = vt7.e;
        if (y9gVar != vt7Var) {
            synchronized (this) {
                if (((y9g) this.c) != vt7Var) {
                    Object zza = ((y9g) this.c).zza();
                    this.b = zza;
                    this.c = vt7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ h13(byte b) {
        this.a = b;
    }
}
