// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class o9c implements h26, g26 {
    public final /* synthetic */ dac a;
    public final /* synthetic */ a87 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ o9c(dac dacVar, a87 a87Var, long j, int i) {
        this.a = dacVar;
        this.b = a87Var;
        this.c = j;
        this.d = i;
    }

    @Override // h26
    public final void a(String str) {
        gl.d3(new k9c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // g26
    public final void o(Exception exc) {
        gl.d3(new bb7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
