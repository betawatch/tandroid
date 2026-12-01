// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ay1 implements yt3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ wqa c;

    public ay1(float f, wqa wqaVar) {
        this.b = f;
        this.c = wqaVar;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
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
