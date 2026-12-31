// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d25 b;
    public final /* synthetic */ yjf c;

    public /* synthetic */ k15(d25 d25Var, yjf yjfVar, byte b) {
        this.a = b;
        this.b = d25Var;
        this.c = yjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.c;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                break;
            case 1:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                break;
            default:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
                d25Var.dismiss();
                break;
        }
    }
}
