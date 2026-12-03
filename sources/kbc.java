// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kbc implements nsa {
    public int a;
    public boolean b;
    public final /* synthetic */ lbc c;

    public kbc(lbc lbcVar) {
        this.c = lbcVar;
    }

    @Override // nsa
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > ol.M(20.0f)) {
            lbc lbcVar = this.c;
            if (lbcVar.r0) {
                return;
            }
            lbcVar.y0.p0 = false;
            lbcVar.r0 = true;
        }
    }
}
