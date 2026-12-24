// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pj0 {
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
        int i2 = d0e.a;
        w1e w1eVar = lud.c;
        Integer valueOf = Integer.valueOf(i);
        return ho4.q("Response Code: ", (!w1eVar.containsKey(valueOf) ? lud.b : (lud) w1eVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
