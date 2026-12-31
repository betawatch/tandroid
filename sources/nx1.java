// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nx1 implements qu3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ apa c;

    public nx1(float f, apa apaVar) {
        this.b = f;
        this.c = apaVar;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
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
