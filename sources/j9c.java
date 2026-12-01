// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j9c implements h26, g26 {
    public final /* synthetic */ dac a;
    public final /* synthetic */ a87 b;
    public final /* synthetic */ h21 c;
    public final /* synthetic */ cq2 d;

    public /* synthetic */ j9c(dac dacVar, a87 a87Var, h21 h21Var, cq2 cq2Var) {
        this.a = dacVar;
        this.b = a87Var;
        this.c = h21Var;
        this.d = cq2Var;
    }

    @Override // h26
    public final void a(String str) {
        gl.d3(new s1b(this.a, this.b, str, this.c, this.d, (byte) 8));
    }

    @Override // g26
    public final void o(Exception exc) {
        gl.d3(new gxa((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
