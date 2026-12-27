// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sud implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bvd b;

    public /* synthetic */ sud(bvd bvdVar, byte b) {
        this.a = b;
        this.b = bvdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvd bvdVar = this.b;
        switch (b) {
            case 0:
                bvdVar.x();
                break;
            case 1:
                zud zudVar = bvdVar.Q;
                if (zudVar != null) {
                    long j = zudVar.a;
                    if (j > 0) {
                        bvdVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                uud uudVar = bvdVar.a;
                if (uudVar != null) {
                    uudVar.T1();
                    break;
                }
                break;
            default:
                uud uudVar2 = bvdVar.a;
                if (uudVar2 != null) {
                    uudVar2.S();
                    break;
                }
                break;
        }
    }
}
