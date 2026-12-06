// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sy1 implements yu3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ lta c;

    public sy1(float f, lta ltaVar) {
        this.b = f;
        this.c = ltaVar;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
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
