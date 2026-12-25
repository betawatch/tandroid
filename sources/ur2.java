// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ur2 extends ey5 {
    public final String b;
    public final String c;
    public final String d;

    public ur2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ur2.class != obj.getClass()) {
            return false;
        }
        ur2 ur2Var = (ur2) obj;
        return this.c.equals(ur2Var.c) && this.b.equals(ur2Var.b) && Objects.equals(this.d, ur2Var.d);
    }

    public final int hashCode() {
        int k = yw2.k(yw2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        return k + (str != null ? str.hashCode() : 0);
    }

    @Override // ey5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
