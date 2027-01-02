// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gq1 implements nl8 {
    public boolean a = true;
    public final /* synthetic */ o59 b;

    public gq1(o59 o59Var) {
        this.b = o59Var;
    }

    @Override // nl8
    public final void a(float f, float f2) {
        o59 o59Var = this.b;
        if (f == 0.0f && !this.a) {
            o59Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            o59Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
