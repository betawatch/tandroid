// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ty1 implements ov3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ jva c;

    public ty1(float f, jva jvaVar) {
        this.b = f;
        this.c = jvaVar;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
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
