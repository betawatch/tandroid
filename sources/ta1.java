// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
