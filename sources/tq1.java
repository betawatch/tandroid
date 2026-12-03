// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tq1 implements lo8 {
    public boolean a = true;
    public final /* synthetic */ s99 b;

    public tq1(s99 s99Var) {
        this.b = s99Var;
    }

    @Override // lo8
    public final void a(float f, float f2) {
        s99 s99Var = this.b;
        if (f == 0.0f && !this.a) {
            s99Var.p(false);
            this.a = true;
        } else if (f == 1.0f && this.a) {
            s99Var.setAlpha(1.0f - f2);
            if (f2 == 1.0f) {
                this.a = false;
            }
        }
    }
}
