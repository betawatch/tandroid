// default package

import j$.util.Objects;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hw7 {
    public final Object a;
    public int b;
    public final /* synthetic */ iw7 c;

    public hw7(iw7 iw7Var, int i) {
        this.c = iw7Var;
        this.a = iw7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        iw7 iw7Var = this.c;
        if (i == -1 || i >= iw7Var.c || !Objects.equals(obj, iw7Var.a[i])) {
            this.b = iw7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return iw7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hw7) {
            hw7 hw7Var = (hw7) obj;
            if (a() == hw7Var.a() && Objects.equals(this.a, hw7Var.a)) {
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
