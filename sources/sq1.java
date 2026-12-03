// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class sq1 implements lo8 {
    public boolean a = true;
    public final /* synthetic */ r99 b;

    public sq1(r99 r99Var) {
        this.b = r99Var;
    }

    @Override // lo8
    public final void a(float f, float f2) {
        r99 r99Var = this.b;
        if (f == 0.0f && !this.a) {
            r99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            r99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
