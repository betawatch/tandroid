// default package

import j$.util.Objects;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dp2 extends kr5 {
    public final String b;
    public final String c;
    public final String d;

    public dp2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dp2.class != obj.getClass()) {
            return false;
        }
        dp2 dp2Var = (dp2) obj;
        return this.c.equals(dp2Var.c) && this.b.equals(dp2Var.b) && Objects.equals(this.d, dp2Var.d);
    }

    public final int hashCode() {
        int i = lu2.i(lu2.i(527, 31, this.b), 31, this.c);
        String str = this.d;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // kr5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
