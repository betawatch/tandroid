// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
