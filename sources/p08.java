// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r08 b;
    public final /* synthetic */ qx c;

    public /* synthetic */ p08(r08 r08Var, qx qxVar, byte b) {
        this.a = b;
        this.b = r08Var;
        this.c = qxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx qxVar = this.c;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.p(qxVar, true);
                break;
            default:
                r08Var.f.f(new p08(r08Var, qxVar, (byte) 0));
                break;
        }
    }
}
