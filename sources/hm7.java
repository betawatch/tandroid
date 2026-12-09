// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hm7 {
    public final char a;
    public final int b;
    public final hm7 c;
    public final int d;

    public hm7(char c, jv3 jv3Var, int i, hm7 hm7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = hm7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(jv3Var.a[i].charset()).length;
        length = (hm7Var == null ? 0 : hm7Var.b) != i ? length + 3 : length;
        this.d = hm7Var != null ? length + hm7Var.d : length;
    }
}
