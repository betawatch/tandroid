// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd1 implements mz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd1 b;

    public /* synthetic */ jd1(pd1 pd1Var, byte b) {
        this.a = b;
        this.b = pd1Var;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        pd1 pd1Var = this.b;
        switch (b) {
            case 0:
                pd1Var.g0 = pd1Var.S ? f / 500.0f : 1.0f - (f / 500.0f);
                pd1Var.fragmentView.invalidate();
                break;
            default:
                pd1Var.J = f / 500.0f;
                pd1Var.fragmentView.invalidate();
                break;
        }
    }
}
