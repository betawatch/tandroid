// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rq1 implements ql8 {
    public boolean a = true;
    public final /* synthetic */ x69 b;

    public rq1(x69 x69Var) {
        this.b = x69Var;
    }

    @Override // ql8
    public final void a(float f, float f2) {
        x69 x69Var = this.b;
        if (f == 0.0f && !this.a) {
            x69Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            x69Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
