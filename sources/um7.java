// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class um7 {
    public final char a;
    public final int b;
    public final um7 c;
    public final int d;

    public um7(char c, xv3 xv3Var, int i, um7 um7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = um7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(xv3Var.a[i].charset()).length;
        length = (um7Var == null ? 0 : um7Var.b) != i ? length + 3 : length;
        this.d = um7Var != null ? length + um7Var.d : length;
    }
}
