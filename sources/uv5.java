// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uv5 extends zp5 {
    public final String b;
    public final String c;
    public final String d;

    public uv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uv5.class != obj.getClass()) {
            return false;
        }
        uv5 uv5Var = (uv5) obj;
        return this.c.equals(uv5Var.c) && this.b.equals(uv5Var.b) && this.d.equals(uv5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + zt2.j(zt2.j(527, 31, this.b), 31, this.c);
    }

    @Override // zp5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
