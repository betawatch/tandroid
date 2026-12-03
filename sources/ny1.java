// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ny1 implements su3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ mra c;

    public ny1(float f, mra mraVar) {
        this.b = f;
        this.c = mraVar;
    }

    @Override // su3
    public final void a(nva nvaVar, float f, float f2) {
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
