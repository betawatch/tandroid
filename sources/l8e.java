// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l8e implements b5b {
    public int a;
    public boolean b;
    public final /* synthetic */ m8e c;

    public l8e(m8e m8eVar) {
        this.c = m8eVar;
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > an.M(20.0f)) {
            m8e m8eVar = this.c;
            if (m8eVar.b0) {
                return;
            }
            m8eVar.i0.s0 = false;
            m8eVar.b0 = true;
        }
    }
}
