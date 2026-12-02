// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ri0 {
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
        int i2 = hrd.a;
        btd btdVar = rld.c;
        Integer valueOf = Integer.valueOf(i);
        return nf4.r("Response Code: ", (!btdVar.containsKey(valueOf) ? rld.b : (rld) btdVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
