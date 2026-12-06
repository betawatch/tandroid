// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kob implements t66, Serializable {
    public yu4 a;
    public volatile Object b;
    public final Object c;

    public kob(yu4 yu4Var) {
        yu4Var.getClass();
        this.a = yu4Var;
        this.b = zj5.d;
        this.c = this;
    }

    @Override // t66
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        zj5 zj5Var = zj5.d;
        if (obj2 != zj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == zj5Var) {
                yu4 yu4Var = this.a;
                yu4Var.getClass();
                obj = yu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != zj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
