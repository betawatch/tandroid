// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ay1 implements zt3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ vqa c;

    public ay1(float f, vqa vqaVar) {
        this.b = f;
        this.c = vqaVar;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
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
