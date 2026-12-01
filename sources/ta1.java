// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta1 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ ta1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.d0 = za1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                za1Var.fragmentView.invalidate();
                break;
            default:
                za1Var.G = f / 500.0f;
                za1Var.fragmentView.invalidate();
                break;
        }
    }
}
