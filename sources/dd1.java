// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd1 implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd1 b;

    public /* synthetic */ dd1(jd1 jd1Var, byte b) {
        this.a = b;
        this.b = jd1Var;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        jd1 jd1Var = this.b;
        switch (b) {
            case 0:
                jd1Var.g0 = jd1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                jd1Var.fragmentView.invalidate();
                break;
            default:
                jd1Var.J = f / 500.0f;
                jd1Var.fragmentView.invalidate();
                break;
        }
    }
}
