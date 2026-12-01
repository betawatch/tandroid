// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jw4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final bi2 e;

    public jw4(String str, String str2, String str3, String str4, bi2 bi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = bi2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jw4)) {
            return false;
        }
        jw4 jw4Var = (jw4) obj;
        return this.a.equals(jw4Var.a) && this.b.equals(jw4Var.b) && this.c.equals(jw4Var.c) && this.d.equals(jw4Var.d) && this.e == jw4Var.e;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
