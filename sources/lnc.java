// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lnc implements za6, ya6 {
    public final /* synthetic */ boc a;
    public final /* synthetic */ ug7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ lnc(boc bocVar, ug7 ug7Var, long j, int i) {
        this.a = bocVar;
        this.b = ug7Var;
        this.c = j;
        this.d = i;
    }

    @Override // za6
    public final void a(String str) {
        cm.f3(new hnc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // ya6
    public final void j(Exception exc) {
        cm.f3(new zj7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
