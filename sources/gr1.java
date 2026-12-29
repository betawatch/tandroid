// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gr1 implements kt8 {
    public boolean a = true;
    public final /* synthetic */ ne9 b;

    public gr1(ne9 ne9Var) {
        this.b = ne9Var;
    }

    @Override // kt8
    public final void a(float f, float f2) {
        ne9 ne9Var = this.b;
        if (f == 0.0f && !this.a) {
            ne9Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            ne9Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
