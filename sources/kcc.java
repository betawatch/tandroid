// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class kcc {
    public static final kcc d = new kcc(new b12());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = smc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public kcc(b12 b12Var) {
        this.a = b12Var.a;
        this.b = b12Var.b;
        this.c = b12Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kcc.class == obj.getClass()) {
            kcc kccVar = (kcc) obj;
            if (this.a == kccVar.a && this.b == kccVar.b && this.c == kccVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
