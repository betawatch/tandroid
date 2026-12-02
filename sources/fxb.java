// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
