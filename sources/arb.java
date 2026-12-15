// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class arb implements z86, Serializable {
    public tv4 a;
    public volatile Object b;
    public final Object c;

    public arb(tv4 tv4Var) {
        tv4Var.getClass();
        this.a = tv4Var;
        this.b = cm5.d;
        this.c = this;
    }

    @Override // z86
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        cm5 cm5Var = cm5.d;
        if (obj2 != cm5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == cm5Var) {
                tv4 tv4Var = this.a;
                tv4Var.getClass();
                obj = tv4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != cm5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
