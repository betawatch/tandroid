// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fq1 implements wn8 {
    public boolean a = true;
    public final /* synthetic */ a99 b;

    public fq1(a99 a99Var) {
        this.b = a99Var;
    }

    @Override // wn8
    public final void a(float f, float f2) {
        a99 a99Var = this.b;
        if (f == 0.0f && !this.a) {
            a99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            a99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
