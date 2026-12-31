// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o62 implements v42, te, ui7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;

    public /* synthetic */ o62(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override // ui7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // v42
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        this.b.a(new qm8(mfcVar));
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 1:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                yjfVar.a(bfVar.h(i, true, true));
                break;
        }
    }
}
