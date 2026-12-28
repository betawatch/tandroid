// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ny2 implements v1h {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public ny2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (v1h) this.c;
                if (obj == gn7.e) {
                    obj = ss6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return ss6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // v1h
    public final Object zza() {
        v1h v1hVar = (v1h) this.c;
        gn7 gn7Var = gn7.e;
        if (v1hVar != gn7Var) {
            synchronized (this) {
                if (((v1h) this.c) != gn7Var) {
                    Object zza = ((v1h) this.c).zza();
                    this.b = zza;
                    this.c = gn7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ ny2(byte b) {
        this.a = b;
    }
}
