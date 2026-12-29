// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class grb implements g96, Serializable {
    public vw4 a;
    public volatile Object b;
    public final Object c;

    public grb(vw4 vw4Var) {
        vw4Var.getClass();
        this.a = vw4Var;
        this.b = ach.c;
        this.c = this;
    }

    @Override // g96
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        ach achVar = ach.c;
        if (obj2 != achVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == achVar) {
                vw4 vw4Var = this.a;
                vw4Var.getClass();
                obj = vw4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != ach.c ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
