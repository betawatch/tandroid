// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class os1 implements cz8 {
    public boolean a = true;
    public final /* synthetic */ wk9 b;

    public os1(wk9 wk9Var) {
        this.b = wk9Var;
    }

    @Override // cz8
    public final void a(float f, float f2) {
        wk9 wk9Var = this.b;
        if (f == 0.0f && !this.a) {
            wk9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            wk9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
