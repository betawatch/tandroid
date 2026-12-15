// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ty1 implements qv3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ mva c;

    public ty1(float f, mva mvaVar) {
        this.b = f;
        this.c = mvaVar;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
        if (this.a || f < this.b) {
            return;
        }
        this.a = true;
        try {
            this.c.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
