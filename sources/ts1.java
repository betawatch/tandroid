// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ts1 implements hz8 {
    public boolean a = true;
    public final /* synthetic */ bl9 b;

    public ts1(bl9 bl9Var) {
        this.b = bl9Var;
    }

    @Override // hz8
    public final void a(float f, float f2) {
        bl9 bl9Var = this.b;
        if (f == 0.0f && !this.a) {
            bl9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            bl9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
