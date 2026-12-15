// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ty1 implements rv3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ pva c;

    public ty1(float f, pva pvaVar) {
        this.b = f;
        this.c = pvaVar;
    }

    @Override // rv3
    public final void a(pza pzaVar, float f, float f2) {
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
