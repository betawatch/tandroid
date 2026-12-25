// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mt7 {
    public final char a;
    public final int b;
    public final mt7 c;
    public final int d;

    public mt7(char c, rz3 rz3Var, int i, mt7 mt7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = mt7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(rz3Var.a[i].charset()).length;
        length = (mt7Var == null ? 0 : mt7Var.b) != i ? length + 3 : length;
        this.d = mt7Var != null ? length + mt7Var.d : length;
    }
}
