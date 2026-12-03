// default package

import j$.util.Objects;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class uo2 extends sp5 {
    public final String b;
    public final String c;
    public final String d;

    public uo2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uo2.class != obj.getClass()) {
            return false;
        }
        uo2 uo2Var = (uo2) obj;
        return this.c.equals(uo2Var.c) && this.b.equals(uo2Var.b) && Objects.equals(this.d, uo2Var.d);
    }

    public final int hashCode() {
        int i = zt2.i(zt2.i(527, 31, this.b), 31, this.c);
        String str = this.d;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // sp5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
