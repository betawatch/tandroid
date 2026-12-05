// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fj0 {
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
        int i2 = wtd.a;
        pvd pvdVar = god.c;
        Integer valueOf = Integer.valueOf(i);
        return tg4.r("Response Code: ", (!pvdVar.containsKey(valueOf) ? god.b : (god) pvdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
