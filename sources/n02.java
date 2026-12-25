// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class n02 implements kz3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ g4b c;

    public n02(float f, g4b g4bVar) {
        this.b = f;
        this.c = g4bVar;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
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
