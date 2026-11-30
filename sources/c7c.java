// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class c7c implements g06, f06 {
    public final /* synthetic */ r7c a;
    public final /* synthetic */ y57 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ c7c(r7c r7cVar, y57 y57Var, long j, int i) {
        this.a = r7cVar;
        this.b = y57Var;
        this.c = j;
        this.d = i;
    }

    @Override // g06
    public final void a(String str) {
        gl.d3(new y6c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // f06
    public final void l(Exception exc) {
        gl.d3(new y87((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
