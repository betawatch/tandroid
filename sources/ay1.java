// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
