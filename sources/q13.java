// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q13 implements hse {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public q13() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (hse) this.c;
                if (obj == nu7.e) {
                    obj = yz6.m("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return yz6.m("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // hse
    public final Object zza() {
        hse hseVar = (hse) this.c;
        nu7 nu7Var = nu7.e;
        if (hseVar != nu7Var) {
            synchronized (this) {
                if (((hse) this.c) != nu7Var) {
                    Object zza = ((hse) this.c).zza();
                    this.b = zza;
                    this.c = nu7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ q13(byte b) {
        this.a = b;
    }
}
