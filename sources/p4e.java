// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p4e {
    public static final p4e d = new p4e(new s22());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ufe.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public p4e(s22 s22Var) {
        this.a = s22Var.a;
        this.b = s22Var.b;
        this.c = s22Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p4e.class == obj.getClass()) {
            p4e p4eVar = (p4e) obj;
            if (this.a == p4eVar.a && this.b == p4eVar.b && this.c == p4eVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
