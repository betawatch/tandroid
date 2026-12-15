// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mec implements r56, q56 {
    public final /* synthetic */ hfc a;
    public final /* synthetic */ ab7 b;
    public final /* synthetic */ e31 c;
    public final /* synthetic */ kr2 d;

    public /* synthetic */ mec(hfc hfcVar, ab7 ab7Var, e31 e31Var, kr2 kr2Var) {
        this.a = hfcVar;
        this.b = ab7Var;
        this.c = e31Var;
        this.d = kr2Var;
    }

    @Override // r56
    public final void a(String str) {
        bm.f3(new n6b((Object) this.a, (Object) this.b, (Object) str, (Object) this.c, (Object) this.d, (byte) 9));
    }

    @Override // q56
    public final void k(Exception exc) {
        bm.f3(new a2b((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 17));
    }
}
