// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p02 implements mz3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ g5b c;

    public p02(float f, g5b g5bVar) {
        this.b = f;
        this.c = g5bVar;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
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
