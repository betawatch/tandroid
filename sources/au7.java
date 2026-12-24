// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class au7 {
    public final char a;
    public final int b;
    public final au7 c;
    public final int d;

    public au7(char c, tz3 tz3Var, int i, au7 au7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = au7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(tz3Var.a[i].charset()).length;
        length = (au7Var == null ? 0 : au7Var.b) != i ? length + 3 : length;
        this.d = au7Var != null ? length + au7Var.d : length;
    }
}
