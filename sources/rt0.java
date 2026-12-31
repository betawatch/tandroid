// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rt0 extends z77 {
    public trc D3;
    public final /* synthetic */ boolean E3;
    public final /* synthetic */ pmb F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt0(int i, thc thcVar, boolean z, pmb pmbVar) {
        super(i, thcVar, true, true);
        this.E3 = z;
        this.F3 = pmbVar;
    }

    @Override // z77
    public final trc H0() {
        if (!this.E3) {
            return super.H0();
        }
        trc trcVar = this.D3;
        if (trcVar != null) {
            return trcVar;
        }
        trc n = q9g.n(q9g.w(this.K1, this.F3));
        this.D3 = n;
        return n;
    }

    @Override // z77
    public final boolean b4() {
        return false;
    }

    @Override // z77
    public final boolean c4() {
        return false;
    }
}
