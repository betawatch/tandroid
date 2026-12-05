// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cx7 {
    public final Object a;
    public int b;
    public final /* synthetic */ dx7 c;

    public cx7(dx7 dx7Var, int i) {
        this.c = dx7Var;
        this.a = dx7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        dx7 dx7Var = this.c;
        if (i == -1 || i >= dx7Var.c || !j3f.a(obj, dx7Var.a[i])) {
            this.b = dx7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return dx7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cx7) {
            cx7 cx7Var = (cx7) obj;
            if (a() == cx7Var.a() && j3f.a(this.a, cx7Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return (obj == null ? 0 : obj.hashCode()) ^ a();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int a = a();
        if (a == 1) {
            return valueOf;
        }
        return valueOf + " x " + a;
    }
}
