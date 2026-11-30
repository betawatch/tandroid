// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pi7 {
    public final char a;
    public final int b;
    public final pi7 c;
    public final int d;

    public pi7(char c, lt3 lt3Var, int i, pi7 pi7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = pi7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(lt3Var.a[i].charset()).length;
        length = (pi7Var == null ? 0 : pi7Var.b) != i ? length + 3 : length;
        this.d = pi7Var != null ? length + pi7Var.d : length;
    }
}
