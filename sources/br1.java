// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class br1 implements wq8 {
    public boolean a = true;
    public final /* synthetic */ ec9 b;

    public br1(ec9 ec9Var) {
        this.b = ec9Var;
    }

    @Override // wq8
    public final void a(float f, float f2) {
        ec9 ec9Var = this.b;
        if (f == 0.0f && !this.a) {
            ec9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            ec9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
