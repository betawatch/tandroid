// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dr1 implements gr8 {
    public boolean a = true;
    public final /* synthetic */ nc9 b;

    public dr1(nc9 nc9Var) {
        this.b = nc9Var;
    }

    @Override // gr8
    public final void a(float f, float f2) {
        nc9 nc9Var = this.b;
        if (f == 0.0f && !this.a) {
            nc9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            nc9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
