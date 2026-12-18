// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ooc implements k4b {
    public int a;
    public boolean b;
    public final /* synthetic */ poc c;

    public ooc(poc pocVar) {
        this.c = pocVar;
    }

    @Override // k4b
    public final void Q(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > cm.M(20.0f)) {
            poc pocVar = this.c;
            if (pocVar.b0) {
                return;
            }
            pocVar.i0.s0 = false;
            pocVar.b0 = true;
        }
    }
}
