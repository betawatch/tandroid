// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i02 implements gz3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ y4b c;

    public i02(float f, y4b y4bVar) {
        this.b = f;
        this.c = y4bVar;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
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
