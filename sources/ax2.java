// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ax2 implements ddh {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public ax2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (ddh) this.c;
                if (obj == fk7.f) {
                    obj = zo6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return zo6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // ddh
    public final Object zza() {
        ddh ddhVar = (ddh) this.c;
        fk7 fk7Var = fk7.f;
        if (ddhVar != fk7Var) {
            synchronized (this) {
                if (((ddh) this.c) != fk7Var) {
                    Object zza = ((ddh) this.c).zza();
                    this.b = zza;
                    this.c = fk7Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ ax2(byte b) {
        this.a = b;
    }
}
