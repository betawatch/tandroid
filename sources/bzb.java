// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bzb implements de6, Serializable {
    public vz4 a;
    public volatile Object b;
    public final Object c;

    public bzb(vz4 vz4Var) {
        vz4Var.getClass();
        this.a = vz4Var;
        this.b = ewe.c;
        this.c = this;
    }

    @Override // de6
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        ewe eweVar = ewe.c;
        if (obj2 != eweVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == eweVar) {
                vz4 vz4Var = this.a;
                vz4Var.getClass();
                obj = vz4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != ewe.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
