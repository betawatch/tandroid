// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tp1 implements qm8 {
    public boolean a = true;
    public final /* synthetic */ w79 b;

    public tp1(w79 w79Var) {
        this.b = w79Var;
    }

    @Override // qm8
    public final void a(float f, float f2) {
        w79 w79Var = this.b;
        if (f == 0.0f && !this.a) {
            w79Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            w79Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
