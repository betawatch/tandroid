// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gnc implements za6, ya6 {
    public final /* synthetic */ boc a;
    public final /* synthetic */ ug7 b;
    public final /* synthetic */ w31 c;
    public final /* synthetic */ ps2 d;

    public /* synthetic */ gnc(boc bocVar, ug7 ug7Var, w31 w31Var, ps2 ps2Var) {
        this.a = bocVar;
        this.b = ug7Var;
        this.c = w31Var;
        this.d = ps2Var;
    }

    @Override // za6
    public final void a(String str) {
        cm.f3(new keb((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (Object) this.d, (byte) 9));
    }

    @Override // ya6
    public final void j(Exception exc) {
        cm.f3(new r9b((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 18));
    }
}
