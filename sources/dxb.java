// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxb b;

    public /* synthetic */ dxb(nxb nxbVar, byte b) {
        this.a = b;
        this.b = nxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nxb nxbVar = this.b;
        switch (b) {
            case 0:
                lxb lxbVar = nxbVar.N;
                if (lxbVar != null) {
                    long j = lxbVar.a;
                    if (j > 0) {
                        nxbVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                gxb gxbVar = nxbVar.a;
                if (gxbVar != null) {
                    gxbVar.V1();
                    break;
                }
                break;
            default:
                gxb gxbVar2 = nxbVar.a;
                if (gxbVar2 != null) {
                    gxbVar2.V();
                    break;
                }
                break;
        }
    }
}
