// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class or2 extends zx5 {
    public final String b;
    public final String c;
    public final String d;

    public or2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || or2.class != obj.getClass()) {
            return false;
        }
        or2 or2Var = (or2) obj;
        return this.c.equals(or2Var.c) && this.b.equals(or2Var.b) && Objects.equals(this.d, or2Var.d);
    }

    public final int hashCode() {
        int k = sw2.k(sw2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        return k + (str != null ? str.hashCode() : 0);
    }

    @Override // zx5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
