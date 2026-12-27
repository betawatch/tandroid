// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v29 {
    public final String a;
    public final String b;
    public final int c;

    public v29(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v29)) {
            return false;
        }
        v29 v29Var = (v29) obj;
        return this.a.equals(v29Var.a) && this.b.equals(v29Var.b);
    }

    public final int hashCode() {
        return this.c;
    }
}
