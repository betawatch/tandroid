// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e46 extends zx5 {
    public final String b;
    public final String c;
    public final String d;

    public e46(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e46.class != obj.getClass()) {
            return false;
        }
        e46 e46Var = (e46) obj;
        return this.c.equals(e46Var.c) && this.b.equals(e46Var.b) && this.d.equals(e46Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + sw2.k(sw2.k(527, 31, this.b), 31, this.c);
    }

    @Override // zx5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
