// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bl7 {
    public final char a;
    public final int b;
    public final bl7 c;
    public final int d;

    public bl7(char c, fv3 fv3Var, int i, bl7 bl7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = bl7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(fv3Var.a[i].charset()).length;
        length = (bl7Var == null ? 0 : bl7Var.b) != i ? length + 3 : length;
        this.d = bl7Var != null ? length + bl7Var.d : length;
    }
}
