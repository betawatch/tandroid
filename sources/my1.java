// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class my1 implements sv3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ oxa c;

    public my1(float f, oxa oxaVar) {
        this.b = f;
        this.c = oxaVar;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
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
