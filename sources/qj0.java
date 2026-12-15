// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qj0 {
    public int a;
    public int b;
    public String c;

    public static h1 a() {
        h1 h1Var = new h1();
        h1Var.b = 0;
        h1Var.c = "";
        return h1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = qwd.a;
        kyd kydVar = brd.c;
        Integer valueOf = Integer.valueOf(i);
        return jo4.q("Response Code: ", (!kydVar.containsKey(valueOf) ? brd.b : (brd) kydVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
