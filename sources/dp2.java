// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dp2 extends jr5 {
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
        int i = ku2.i(ku2.i(527, 31, this.b), 31, this.c);
        String str = this.d;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // jr5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
