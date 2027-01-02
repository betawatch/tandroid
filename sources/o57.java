// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o57 extends n57 {
    public final /* synthetic */ byte D3;
    public final /* synthetic */ r57 E3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o57(r57 r57Var, int i, lgc lgcVar, int i2) {
        super(i, lgcVar, true, false);
        this.E3 = r57Var;
        this.D3 = i2;
    }

    @Override // n57
    public final boolean D5() {
        if (this.E3.k) {
            return false;
        }
        return super.D5();
    }

    @Override // n57
    public final void o0(w8d w8dVar) {
        super.o0(w8dVar);
        if (this.D3 == 2) {
            this.E3.b(this);
        }
    }
}
