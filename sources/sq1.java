// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sq1 implements tp8 {
    public boolean a = true;
    public final /* synthetic */ za9 b;

    public sq1(za9 za9Var) {
        this.b = za9Var;
    }

    @Override // tp8
    public final void a(float f, float f2) {
        za9 za9Var = this.b;
        if (f == 0.0f && !this.a) {
            za9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            za9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
