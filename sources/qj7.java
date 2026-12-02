// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qj7 {
    public final char a;
    public final int b;
    public final qj7 c;
    public final int d;

    public qj7(char c, fu3 fu3Var, int i, qj7 qj7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = qj7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(fu3Var.a[i].charset()).length;
        length = (qj7Var == null ? 0 : qj7Var.b) != i ? length + 3 : length;
        this.d = qj7Var != null ? length + qj7Var.d : length;
    }
}
