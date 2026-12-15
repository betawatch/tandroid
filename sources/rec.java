// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rec implements r56, q56 {
    public final /* synthetic */ hfc a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ rec(hfc hfcVar, ab7 ab7Var, long j, int i) {
        this.a = hfcVar;
        this.b = ab7Var;
        this.c = j;
        this.d = i;
    }

    @Override // r56
    public final void a(String str) {
        bm.f3(new nec(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // q56
    public final void k(Exception exc) {
        bm.f3(new ge7((Object) this.a, (Object) this.b, this.c, this.d, (byte) 20));
    }
}
