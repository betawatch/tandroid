// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fwd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ owd b;

    public /* synthetic */ fwd(owd owdVar, byte b) {
        this.a = b;
        this.b = owdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        owd owdVar = this.b;
        switch (b) {
            case 0:
                owdVar.x();
                break;
            case 1:
                mwd mwdVar = owdVar.Q;
                if (mwdVar != null) {
                    long j = mwdVar.a;
                    if (j > 0) {
                        owdVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                hwd hwdVar = owdVar.a;
                if (hwdVar != null) {
                    hwdVar.T1();
                    break;
                }
                break;
            default:
                hwd hwdVar2 = owdVar.a;
                if (hwdVar2 != null) {
                    hwdVar2.S();
                    break;
                }
                break;
        }
    }
}
