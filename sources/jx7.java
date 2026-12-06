// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jx7 {
    public final Object a;
    public int b;
    public final /* synthetic */ kx7 c;

    public jx7(kx7 kx7Var, int i) {
        this.c = kx7Var;
        this.a = kx7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        kx7 kx7Var = this.c;
        if (i == -1 || i >= kx7Var.c || !n3f.a(obj, kx7Var.a[i])) {
            this.b = kx7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return kx7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jx7) {
            jx7 jx7Var = (jx7) obj;
            if (a() == jx7Var.a() && n3f.a(this.a, jx7Var.a)) {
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
