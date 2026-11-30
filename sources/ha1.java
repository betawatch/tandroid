// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha1 implements et3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na1 b;

    public /* synthetic */ ha1(na1 na1Var, byte b) {
        this.a = b;
        this.b = na1Var;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        na1 na1Var = this.b;
        switch (b) {
            case 0:
                na1Var.d0 = na1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                na1Var.fragmentView.invalidate();
                break;
            default:
                na1Var.G = f / 500.0f;
                na1Var.fragmentView.invalidate();
                break;
        }
    }
}
