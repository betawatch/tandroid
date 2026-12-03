// default package

import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pmb implements f66, Serializable {
    public lu4 a;
    public volatile Object b;
    public final Object c;

    public pmb(lu4 lu4Var) {
        lu4Var.getClass();
        this.a = lu4Var;
        this.b = lj5.d;
        this.c = this;
    }

    @Override // f66
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        lj5 lj5Var = lj5.d;
        if (obj2 != lj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == lj5Var) {
                lu4 lu4Var = this.a;
                lu4Var.getClass();
                obj = lu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != lj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
