// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class rcc implements t46, s46 {
    public final /* synthetic */ hdc a;
    public final /* synthetic */ ca7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ rcc(hdc hdcVar, ca7 ca7Var, long j, int i) {
        this.a = hdcVar;
        this.b = ca7Var;
        this.c = j;
        this.d = i;
    }

    @Override // t46
    public final void a(String str) {
        am.f3(new ncc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // s46
    public final void r(Exception exc) {
        am.f3(new gd7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
