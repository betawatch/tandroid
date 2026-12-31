// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nq1 implements mo8 {
    public boolean a = true;
    public final /* synthetic */ c99 b;

    public nq1(c99 c99Var) {
        this.b = c99Var;
    }

    @Override // mo8
    public final void a(float f, float f2) {
        c99 c99Var = this.b;
        if (f == 0.0f && !this.a) {
            c99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            c99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
