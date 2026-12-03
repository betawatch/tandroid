// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pmb implements e66, Serializable {
    public ku4 a;
    public volatile Object b;
    public final Object c;

    public pmb(ku4 ku4Var) {
        ku4Var.getClass();
        this.a = ku4Var;
        this.b = kj5.d;
        this.c = this;
    }

    @Override // e66
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        kj5 kj5Var = kj5.d;
        if (obj2 != kj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == kj5Var) {
                ku4 ku4Var = this.a;
                ku4Var.getClass();
                obj = ku4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != kj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
