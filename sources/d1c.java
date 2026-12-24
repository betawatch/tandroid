// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d1c implements mf6, Serializable {
    public a15 a;
    public volatile Object b;
    public final Object c;

    public d1c(a15 a15Var) {
        a15Var.getClass();
        this.a = a15Var;
        this.b = sye.c;
        this.c = this;
    }

    @Override // mf6
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        sye syeVar = sye.c;
        if (obj2 != syeVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == syeVar) {
                a15 a15Var = this.a;
                a15Var.getClass();
                obj = a15Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != sye.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
