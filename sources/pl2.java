// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql2 b;

    public /* synthetic */ pl2(ql2 ql2Var, byte b) {
        this.a = b;
        this.b = ql2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ql2 ql2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = ql2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = ql2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
