// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sq1 implements ko8 {
    public boolean a = true;
    public final /* synthetic */ q99 b;

    public sq1(q99 q99Var) {
        this.b = q99Var;
    }

    @Override // ko8
    public final void a(float f, float f2) {
        q99 q99Var = this.b;
        if (f == 0.0f && !this.a) {
            q99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            q99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
