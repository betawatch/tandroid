// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cob implements o66, Serializable {
    public tu4 a;
    public volatile Object b;
    public final Object c;

    public cob(tu4 tu4Var) {
        tu4Var.getClass();
        this.a = tu4Var;
        this.b = tj5.d;
        this.c = this;
    }

    @Override // o66
    public final Object getValue() {
        Object obj;
        Object obj2 = this.b;
        tj5 tj5Var = tj5.d;
        if (obj2 != tj5Var) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == tj5Var) {
                tu4 tu4Var = this.a;
                tu4Var.getClass();
                obj = tu4Var.invoke();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.b != tj5.d ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
