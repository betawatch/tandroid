// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nqb implements u86, Serializable {
    public ov4 a;
    public volatile Object b;
    public final Object c;

    public nqb(ov4 ov4Var) {
        ov4Var.getClass();
        this.a = ov4Var;
        this.b = xl5.d;
        this.c = this;
    }

    @Override // u86
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        xl5 xl5Var = xl5.d;
        if (obj2 != xl5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == xl5Var) {
                ov4 ov4Var = this.a;
                ov4Var.getClass();
                obj = ov4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != xl5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
