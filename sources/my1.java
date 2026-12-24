// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
