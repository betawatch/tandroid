// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h02 implements fz3 {
    public boolean a = false;
    public final /* synthetic */ float b;
    public final /* synthetic */ z3b c;

    public h02(float f, z3b z3bVar) {
        this.b = f;
        this.c = z3bVar;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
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
