// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ot0 extends n57 {
    public prc D3;
    public final /* synthetic */ boolean E3;
    public final /* synthetic */ ghb F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(int i, lgc lgcVar, boolean z, ghb ghbVar) {
        super(i, lgcVar, true, true);
        this.E3 = z;
        this.F3 = ghbVar;
    }

    @Override // n57
    public final prc H0() {
        if (!this.E3) {
            return super.H0();
        }
        prc prcVar = this.D3;
        if (prcVar != null) {
            return prcVar;
        }
        prc n = l9g.n(l9g.w(this.K1, this.F3));
        this.D3 = n;
        return n;
    }

    @Override // n57
    public final boolean b4() {
        return false;
    }

    @Override // n57
    public final boolean c4() {
        return false;
    }
}
