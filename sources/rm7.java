// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rm7 {
    public final char a;
    public final int b;
    public final rm7 c;
    public final int d;

    public rm7(char c, vv3 vv3Var, int i, rm7 rm7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = rm7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(vv3Var.a[i].charset()).length;
        length = (rm7Var == null ? 0 : rm7Var.b) != i ? length + 3 : length;
        this.d = rm7Var != null ? length + rm7Var.d : length;
    }
}
