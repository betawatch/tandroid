// default package

import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cpb implements y76, Serializable {
    public bv4 a;
    public volatile Object b;
    public final Object c;

    public cpb(bv4 bv4Var) {
        bv4Var.getClass();
        this.a = bv4Var;
        this.b = cl5.d;
        this.c = this;
    }

    @Override // y76
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        cl5 cl5Var = cl5.d;
        if (obj2 != cl5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == cl5Var) {
                bv4 bv4Var = this.a;
                bv4Var.getClass();
                obj = bv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != cl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
