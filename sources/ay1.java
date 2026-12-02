// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
