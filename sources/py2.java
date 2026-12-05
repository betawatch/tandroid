// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class py2 implements pce {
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
                Object obj = (pce) this.c;
                if (obj == gl2.f) {
                    obj = wx6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return wx6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // pce
    public final Object zza() {
        pce pceVar = (pce) this.c;
        gl2 gl2Var = gl2.f;
        if (pceVar != gl2Var) {
            synchronized (this) {
                if (((pce) this.c) != gl2Var) {
                    Object zza = ((pce) this.c).zza();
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
