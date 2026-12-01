// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fq1 implements vn8 {
    public boolean a = true;
    public final /* synthetic */ y89 b;

    public fq1(y89 y89Var) {
        this.b = y89Var;
    }

    @Override // vn8
    public final void a(float f, float f2) {
        y89 y89Var = this.b;
        if (f == 0.0f && !this.a) {
            y89Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            y89Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
