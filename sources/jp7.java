// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jp7 implements ec1, ywc {
    public final gc1 a;
    public final /* synthetic */ kp7 b;

    public jp7(kp7 kp7Var, gc1 gc1Var) {
        this.b = kp7Var;
        this.a = gc1Var;
    }

    @Override // ywc
    public final void a(y6a y6aVar, int i) {
        this.a.a(y6aVar, i);
    }

    @Override // ec1
    public final qv2 b(Object obj, tv4 tv4Var) {
        kp7 kp7Var = this.b;
        fc1 fc1Var = new fc1(kp7Var, this);
        qv2 E = this.a.E((mhc) obj, fc1Var);
        if (E != null) {
            kp7.h.set(kp7Var, null);
        }
        return E;
    }

    @Override // ec1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // dz2
    public final qz2 getContext() {
        return this.a.e;
    }

    @Override // dz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
