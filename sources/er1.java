// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class er1 implements sr8 {
    public boolean a = true;
    public final /* synthetic */ vc9 b;

    public er1(vc9 vc9Var) {
        this.b = vc9Var;
    }

    @Override // sr8
    public final void a(float f, float f2) {
        vc9 vc9Var = this.b;
        if (f == 0.0f && !this.a) {
            vc9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            vc9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
