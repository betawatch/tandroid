// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class neb implements q36, Serializable {
    public ls4 a;
    public volatile Object b;
    public final Object c;

    public neb(ls4 ls4Var) {
        ls4Var.getClass();
        this.a = ls4Var;
        this.b = hjh.d;
        this.c = this;
    }

    @Override // q36
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        hjh hjhVar = hjh.d;
        if (obj2 != hjhVar) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == hjhVar) {
                ls4 ls4Var = this.a;
                ls4Var.getClass();
                obj = ls4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != hjh.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
