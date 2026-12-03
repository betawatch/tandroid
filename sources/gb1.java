// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb1 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb1 b;

    public /* synthetic */ gb1(mb1 mb1Var, byte b) {
        this.a = b;
        this.b = mb1Var;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        mb1 mb1Var = this.b;
        switch (b) {
            case 0:
                mb1Var.d0 = mb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                mb1Var.fragmentView.invalidate();
                break;
            default:
                mb1Var.G = f / 500.0f;
                mb1Var.fragmentView.invalidate();
                break;
        }
    }
}
