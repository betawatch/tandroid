// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rt7 {
    public final Object a;
    public int b;
    public final /* synthetic */ st7 c;

    public rt7(st7 st7Var, int i) {
        this.c = st7Var;
        this.a = st7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        st7 st7Var = this.c;
        if (i == -1 || i >= st7Var.c || !Objects.equals(obj, st7Var.a[i])) {
            this.b = st7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return st7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rt7) {
            rt7 rt7Var = (rt7) obj;
            if (a() == rt7Var.a() && Objects.equals(this.a, rt7Var.a)) {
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
