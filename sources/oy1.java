// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oy1 implements gw3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ rva c;

    public oy1(float f, rva rvaVar) {
        this.b = f;
        this.c = rvaVar;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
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
