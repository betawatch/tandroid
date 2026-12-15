// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ufc implements lwa {
    public int a;
    public boolean b;
    public final /* synthetic */ vfc c;

    public ufc(vfc vfcVar) {
        this.c = vfcVar;
    }

    @Override // lwa
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > bm.M(20.0f)) {
            vfc vfcVar = this.c;
            if (vfcVar.V) {
                return;
            }
            vfcVar.f0.p0 = false;
            vfcVar.V = true;
        }
    }
}
