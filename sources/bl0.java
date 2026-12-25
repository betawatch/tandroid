// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bl0 {
    public int a;
    public int b;
    public String c;

    public static g1 a() {
        g1 g1Var = new g1();
        g1Var.b = 0;
        g1Var.c = "";
        return g1Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = f8e.a;
        z9e z9eVar = q2e.c;
        Integer valueOf = Integer.valueOf(i);
        return jz6.o("Response Code: ", (!z9eVar.containsKey(valueOf) ? q2e.b : (q2e) z9eVar.get(valueOf)).toString(), ", Debug Message: ", this.c);
    }
}
