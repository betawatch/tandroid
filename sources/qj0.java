// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        int i2 = owd.a;
        iyd iydVar = zqd.c;
        Integer valueOf = Integer.valueOf(i);
        return io4.q("Response Code: ", (!iydVar.containsKey(valueOf) ? zqd.b : (zqd) iydVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
