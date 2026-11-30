// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dx2 implements y8e {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public dx2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (y8e) this.c;
                if (obj == ak2.f) {
                    obj = uv6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return uv6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // y8e
    public final Object zza() {
        y8e y8eVar = (y8e) this.c;
        ak2 ak2Var = ak2.f;
        if (y8eVar != ak2Var) {
            synchronized (this) {
                if (((y8e) this.c) != ak2Var) {
                    Object zza = ((y8e) this.c).zza();
                    this.b = zza;
                    this.c = ak2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ dx2(byte b) {
        this.a = b;
    }
}
