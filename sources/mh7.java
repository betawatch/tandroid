// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mh7 {
    public final char a;
    public final int b;
    public final mh7 c;
    public final int d;

    public mh7(char c, ht3 ht3Var, int i, mh7 mh7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = mh7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(ht3Var.a[i].charset()).length;
        length = (mh7Var == null ? 0 : mh7Var.b) != i ? length + 3 : length;
        this.d = mh7Var != null ? length + mh7Var.d : length;
    }
}
