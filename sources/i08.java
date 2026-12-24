// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class i08 {
    public final Object a;
    public int b;
    public final /* synthetic */ j08 c;

    public i08(j08 j08Var, int i) {
        this.c = j08Var;
        this.a = j08Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        j08 j08Var = this.c;
        if (i == -1 || i >= j08Var.c || !n9f.a(obj, j08Var.a[i])) {
            this.b = j08Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return j08Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i08) {
            i08 i08Var = (i08) obj;
            if (a() == i08Var.a() && n9f.a(this.a, i08Var.a)) {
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
