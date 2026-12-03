// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oy1 implements tu3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ mra c;

    public oy1(float f, mra mraVar) {
        this.b = f;
        this.c = mraVar;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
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
