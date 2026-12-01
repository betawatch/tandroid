// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class m9c implements g26, f26 {
    public final /* synthetic */ gac a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ h21 c;
    public final /* synthetic */ cq2 d;

    public /* synthetic */ m9c(gac gacVar, z77 z77Var, h21 h21Var, cq2 cq2Var) {
        this.a = gacVar;
        this.b = z77Var;
        this.c = h21Var;
        this.d = cq2Var;
    }

    @Override // g26
    public final void a(String str) {
        gl.d3(new t1b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // f26
    public final void l(Exception exc) {
        gl.d3(new hxa((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
