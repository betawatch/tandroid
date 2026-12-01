// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pxb b;

    public /* synthetic */ fxb(pxb pxbVar, byte b) {
        this.a = b;
        this.b = pxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pxb pxbVar = this.b;
        switch (b) {
            case 0:
                nxb nxbVar = pxbVar.N;
                if (nxbVar != null) {
                    long j = nxbVar.a;
                    if (j > 0) {
                        pxbVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                jxb jxbVar = pxbVar.a;
                if (jxbVar != null) {
                    jxbVar.V1();
                    break;
                }
                break;
            default:
                jxb jxbVar2 = pxbVar.a;
                if (jxbVar2 != null) {
                    jxbVar2.V();
                    break;
                }
                break;
        }
    }
}
