// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ny1 implements fw3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ xta c;

    public ny1(float f, xta xtaVar) {
        this.b = f;
        this.c = xtaVar;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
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
