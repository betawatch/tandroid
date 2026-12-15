// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jz2 implements mfe {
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
                Object obj = (mfe) this.c;
                if (obj == bm2.f) {
                    obj = jo4.x("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return jo4.x("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // mfe
    public final Object zza() {
        mfe mfeVar = (mfe) this.c;
        bm2 bm2Var = bm2.f;
        if (mfeVar != bm2Var) {
            synchronized (this) {
                if (((mfe) this.c) != bm2Var) {
                    Object zza = ((mfe) this.c).zza();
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
