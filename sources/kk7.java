// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kk7 {
    public final char a;
    public final int b;
    public final kk7 c;
    public final int d;

    public kk7(char c, zu3 zu3Var, int i, kk7 kk7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = kk7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(zu3Var.a[i].charset()).length;
        length = (kk7Var == null ? 0 : kk7Var.b) != i ? length + 3 : length;
        this.d = kk7Var != null ? length + kk7Var.d : length;
    }
}
