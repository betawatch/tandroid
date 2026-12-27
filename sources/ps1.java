// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ps1 implements c09 {
    public boolean a = true;
    public final /* synthetic */ vl9 b;

    public ps1(vl9 vl9Var) {
        this.b = vl9Var;
    }

    @Override // c09
    public final void a(float f, float f2) {
        vl9 vl9Var = this.b;
        if (f == 0.0f && !this.a) {
            vl9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            vl9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
