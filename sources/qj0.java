// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        int i2 = ewd.a;
        yxd yxdVar = pqd.c;
        Integer valueOf = Integer.valueOf(i);
        return go4.q("Response Code: ", (!yxdVar.containsKey(valueOf) ? pqd.b : (pqd) yxdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
