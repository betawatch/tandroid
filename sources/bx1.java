// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bx1 implements gt3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ dka c;

    public bx1(float f, dka dkaVar) {
        this.b = f;
        this.c = dkaVar;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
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
