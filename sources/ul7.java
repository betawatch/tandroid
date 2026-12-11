// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ul7 {
    public final char a;
    public final int b;
    public final ul7 c;
    public final int d;

    public ul7(char c, hv3 hv3Var, int i, ul7 ul7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = ul7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(hv3Var.a[i].charset()).length;
        length = (ul7Var == null ? 0 : ul7Var.b) != i ? length + 3 : length;
        this.d = ul7Var != null ? length + ul7Var.d : length;
    }
}
