// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ii7 {
    public final char a;
    public final int b;
    public final ii7 c;
    public final int d;

    public ii7(char c, gu3 gu3Var, int i, ii7 ii7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = ii7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(gu3Var.a[i].charset()).length;
        length = (ii7Var == null ? 0 : ii7Var.b) != i ? length + 3 : length;
        this.d = ii7Var != null ? length + ii7Var.d : length;
    }
}
