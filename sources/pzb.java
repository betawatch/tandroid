// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pzb implements cf6, Serializable {
    public t05 a;
    public volatile Object b;
    public final Object c;

    public pzb(t05 t05Var) {
        t05Var.getClass();
        this.a = t05Var;
        this.b = jgg.c;
        this.c = this;
    }

    @Override // cf6
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        jgg jggVar = jgg.c;
        if (obj2 != jggVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == jggVar) {
                t05 t05Var = this.a;
                t05Var.getClass();
                obj = t05Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != jgg.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
