// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ox1 implements et3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ ppa c;

    public ox1(float f, ppa ppaVar) {
        this.b = f;
        this.c = ppaVar;
    }

    @Override // et3
    public final void a(pta ptaVar, float f, float f2) {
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
