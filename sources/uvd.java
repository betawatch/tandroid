// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uvd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwd b;

    public /* synthetic */ uvd(bwd bwdVar, byte b) {
        this.a = b;
        this.b = bwdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bwd bwdVar = this.b;
        switch (b) {
            case 0:
                bwdVar.b(false);
                break;
            case 1:
                bwdVar.c();
                break;
            default:
                bwdVar.b(false);
                break;
        }
    }
}
