// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hx7 implements vd1, pad {
    public final xd1 a;
    public final /* synthetic */ ix7 b;

    public hx7(ix7 ix7Var, xd1 xd1Var) {
        this.b = ix7Var;
        this.a = xd1Var;
    }

    @Override // pad
    public final void a(rga rgaVar, int i) {
        this.a.a(rgaVar, i);
    }

    @Override // vd1
    public final a36 b(Object obj, q15 q15Var) {
        ix7 ix7Var = this.b;
        wd1 wd1Var = new wd1(ix7Var, this);
        a36 E = this.a.E((etc) obj, wd1Var);
        if (E != null) {
            ix7.h.set(ix7Var, null);
        }
        return E;
    }

    @Override // vd1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // v13
    public final i23 getContext() {
        return this.a.e;
    }

    @Override // v13
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
