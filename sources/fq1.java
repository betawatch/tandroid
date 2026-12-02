// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
