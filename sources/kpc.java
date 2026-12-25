// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kpc implements i5b {
    public int a;
    public boolean b;
    public final /* synthetic */ lpc c;

    public kpc(lpc lpcVar) {
        this.c = lpcVar;
    }

    @Override // i5b
    public final void Q(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > cn.M(20.0f)) {
            lpc lpcVar = this.c;
            if (lpcVar.b0) {
                return;
            }
            lpcVar.i0.s0 = false;
            lpcVar.b0 = true;
        }
    }
}
