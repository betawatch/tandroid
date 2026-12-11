// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class mcc implements t46, s46 {
    public final /* synthetic */ hdc a;
    public final /* synthetic */ ca7 b;
    public final /* synthetic */ e31 c;
    public final /* synthetic */ yq2 d;

    public /* synthetic */ mcc(hdc hdcVar, ca7 ca7Var, e31 e31Var, yq2 yq2Var) {
        this.a = hdcVar;
        this.b = ca7Var;
        this.c = e31Var;
        this.d = yq2Var;
    }

    @Override // t46
    public final void a(String str) {
        am.f3(new y4b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (Object) this.d, (byte) 9));
    }

    @Override // s46
    public final void r(Exception exc) {
        am.f3(new p0b((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 16));
    }
}
