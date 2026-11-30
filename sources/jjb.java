// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jjb implements j36, Serializable {
    public ps4 a;
    public volatile Object b;
    public final Object c;

    public jjb(ps4 ps4Var) {
        ps4Var.getClass();
        this.a = ps4Var;
        this.b = og5.d;
        this.c = this;
    }

    @Override // j36
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        og5 og5Var = og5.d;
        if (obj2 != og5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == og5Var) {
                ps4 ps4Var = this.a;
                ps4Var.getClass();
                obj = ps4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != og5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
