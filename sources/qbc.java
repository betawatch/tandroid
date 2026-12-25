// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ acc b;

    public /* synthetic */ qbc(acc accVar, byte b) {
        this.a = b;
        this.b = accVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        acc accVar = this.b;
        switch (b) {
            case 0:
                accVar.x();
                break;
            case 1:
                ybc ybcVar = accVar.Q;
                if (ybcVar != null) {
                    long j = ybcVar.a;
                    if (j > 0) {
                        accVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                sbc sbcVar = accVar.a;
                if (sbcVar != null) {
                    sbcVar.r0();
                    break;
                }
                break;
            default:
                sbc sbcVar2 = accVar.a;
                if (sbcVar2 != null) {
                    sbcVar2.G();
                    break;
                }
                break;
        }
    }
}
