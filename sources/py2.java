// default package

import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class py2 implements p5h {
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
                Object obj = (p5h) this.c;
                if (obj == lo7.e) {
                    obj = zt6.o("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return zt6.o("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override // p5h
    public final Object zza() {
        p5h p5hVar = (p5h) this.c;
        lo7 lo7Var = lo7.e;
        if (p5hVar != lo7Var) {
            synchronized (this) {
                if (((p5h) this.c) != lo7Var) {
                    Object zza = ((p5h) this.c).zza();
                    this.b = zza;
                    this.c = lo7Var;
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
