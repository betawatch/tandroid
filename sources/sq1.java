// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
