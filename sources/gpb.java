// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gpb implements a86, Serializable {
    public dv4 a;
    public volatile Object b;
    public final Object c;

    public gpb(dv4 dv4Var) {
        dv4Var.getClass();
        this.a = dv4Var;
        this.b = dl5.d;
        this.c = this;
    }

    @Override // a86
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        dl5 dl5Var = dl5.d;
        if (obj2 != dl5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == dl5Var) {
                dv4 dv4Var = this.a;
                dv4Var.getClass();
                obj = dv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != dl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
