// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kj0 {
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
        int i2 = bud.a;
        uvd uvdVar = lod.c;
        Integer valueOf = Integer.valueOf(i);
        return xg4.q("Response Code: ", (!uvdVar.containsKey(valueOf) ? lod.b : (lod) uvdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
