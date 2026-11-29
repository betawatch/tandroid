// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class my1 implements zt3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ qoa c;

    public my1(float f, qoa qoaVar) {
        this.b = f;
        this.c = qoaVar;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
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
