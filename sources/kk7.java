// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
