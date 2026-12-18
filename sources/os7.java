// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class os7 {
    public final char a;
    public final int b;
    public final os7 c;
    public final int d;

    public os7(char c, ly3 ly3Var, int i, os7 os7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = os7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(ly3Var.a[i].charset()).length;
        length = (os7Var == null ? 0 : os7Var.b) != i ? length + 3 : length;
        this.d = os7Var != null ? length + os7Var.d : length;
    }
}
