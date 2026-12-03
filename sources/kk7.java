// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kk7 {
    public final char a;
    public final int b;
    public final kk7 c;
    public final int d;

    public kk7(char c, av3 av3Var, int i, kk7 kk7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = kk7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(av3Var.a[i].charset()).length;
        length = (kk7Var == null ? 0 : kk7Var.b) != i ? length + 3 : length;
        this.d = kk7Var != null ? length + kk7Var.d : length;
    }
}
