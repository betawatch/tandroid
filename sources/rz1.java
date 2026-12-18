// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rz1 implements ey3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ k3b c;

    public rz1(float f, k3b k3bVar) {
        this.b = f;
        this.c = k3bVar;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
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
