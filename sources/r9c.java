// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class r9c implements g26, f26 {
    public final /* synthetic */ gac a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ r9c(gac gacVar, z77 z77Var, long j, int i) {
        this.a = gacVar;
        this.b = z77Var;
        this.c = j;
        this.d = i;
    }

    @Override // g26
    public final void a(String str) {
        gl.d3(new n9c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // f26
    public final void l(Exception exc) {
        gl.d3(new bb7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
