// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jz2 implements yee {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public jz2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (yee) this.c;
                if (obj == bm2.f) {
                    obj = go4.x("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return go4.x("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // yee
    public final Object zza() {
        yee yeeVar = (yee) this.c;
        bm2 bm2Var = bm2.f;
        if (yeeVar != bm2Var) {
            synchronized (this) {
                if (((yee) this.c) != bm2Var) {
                    Object zza = ((yee) this.c).zza();
                    this.b = zza;
                    this.c = bm2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ jz2(byte b) {
        this.a = b;
    }
}
