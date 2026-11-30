// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class gi0 {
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
        int i2 = lod.a;
        eqd eqdVar = vid.c;
        Integer valueOf = Integer.valueOf(i);
        return me4.q("Response Code: ", (!eqdVar.containsKey(valueOf) ? vid.b : (vid) eqdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
