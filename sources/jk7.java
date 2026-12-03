// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jk7 {
    public final char a;
    public final int b;
    public final jk7 c;
    public final int d;

    public jk7(char c, zu3 zu3Var, int i, jk7 jk7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = jk7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(zu3Var.a[i].charset()).length;
        length = (jk7Var == null ? 0 : jk7Var.b) != i ? length + 3 : length;
        this.d = jk7Var != null ? length + jk7Var.d : length;
    }
}
