// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m35 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final fl2 e;

    public m35(String str, String str2, String str3, String str4, fl2 fl2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = fl2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m35)) {
            return false;
        }
        m35 m35Var = (m35) obj;
        return this.a.equals(m35Var.a) && this.b.equals(m35Var.b) && this.c.equals(m35Var.c) && this.d.equals(m35Var.d) && this.e == m35Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
