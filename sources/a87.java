// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class a87 extends z77 {
    public final /* synthetic */ byte D3;
    public final /* synthetic */ d87 E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a87(d87 d87Var, int i, thc thcVar, int i2) {
        super(i, thcVar, true, false);
        this.E3 = d87Var;
        this.D3 = i2;
    }

    @Override // z77
    public final boolean D5() {
        if (this.E3.k) {
            return false;
        }
        return super.D5();
    }

    @Override // z77
    public final void o0(s8d s8dVar) {
        super.o0(s8dVar);
        if (this.D3 == 2) {
            this.E3.b(this);
        }
    }
}
