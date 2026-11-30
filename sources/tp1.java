// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tp1 implements gl8 {
    public boolean a = true;
    public final /* synthetic */ q69 b;

    public tp1(q69 q69Var) {
        this.b = q69Var;
    }

    @Override // gl8
    public final void a(float f, float f2) {
        q69 q69Var = this.b;
        if (f == 0.0f && !this.a) {
            q69Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            q69Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
