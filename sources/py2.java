// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class py2 implements zae {
    public final /* synthetic */ byte a;
    public Object b;
    public volatile Object c;

    public py2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (zae) this.c;
                if (obj == gl2.f) {
                    obj = ig4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return ig4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // zae
    public final Object zza() {
        zae zaeVar = (zae) this.c;
        gl2 gl2Var = gl2.f;
        if (zaeVar != gl2Var) {
            synchronized (this) {
                if (((zae) this.c) != gl2Var) {
                    Object zza = ((zae) this.c).zza();
                    this.b = zza;
                    this.c = gl2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public /* synthetic */ py2(byte b) {
        this.a = b;
    }
}
