// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kec implements p56, o56 {
    public final /* synthetic */ afc a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ kec(afc afcVar, xa7 xa7Var, long j, int i) {
        this.a = afcVar;
        this.b = xa7Var;
        this.c = j;
        this.d = i;
    }

    @Override // p56
    public final void a(String str) {
        bm.f3(new gec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // o56
    public final void k(Exception exc) {
        bm.f3(new de7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
