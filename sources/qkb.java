// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qkb implements m46, Serializable {
    public us4 a;
    public volatile Object b;
    public final Object c;

    public qkb(us4 us4Var) {
        us4Var.getClass();
        this.a = us4Var;
        this.b = sh5.d;
        this.c = this;
    }

    @Override // m46
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        sh5 sh5Var = sh5.d;
        if (obj2 != sh5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == sh5Var) {
                us4 us4Var = this.a;
                us4Var.getClass();
                obj = us4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != sh5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
