// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nze implements b66, a66 {
    public final /* synthetic */ i0f a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ o31 c;
    public final /* synthetic */ vq2 d;

    public /* synthetic */ nze(i0f i0fVar, xa7 xa7Var, o31 o31Var, vq2 vq2Var) {
        this.a = i0fVar;
        this.b = xa7Var;
        this.c = o31Var;
        this.d = vq2Var;
    }

    @Override // b66
    public final void a(String str) {
        nm.h3(new n4b(this.a, this.b, str, this.c, this.d, (byte) 11));
    }

    @Override // a66
    public final void o(Exception exc) {
        nm.h3(new k0b((Object) this.a, (Object) this.b, (Object) this.c, (Object) this.d, (byte) 18));
    }
}
