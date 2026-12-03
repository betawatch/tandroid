// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ny1 implements su3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ lra c;

    public ny1(float f, lra lraVar) {
        this.b = f;
        this.c = lraVar;
    }

    @Override // su3
    public final void a(mva mvaVar, float f, float f2) {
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
