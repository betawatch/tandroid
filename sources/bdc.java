// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kdc b;

    public /* synthetic */ bdc(kdc kdcVar, byte b) {
        this.a = b;
        this.b = kdcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kdc kdcVar = this.b;
        switch (b) {
            case 0:
                kdcVar.x();
                break;
            case 1:
                idc idcVar = kdcVar.Q;
                if (idcVar != null) {
                    long j = idcVar.a;
                    if (j > 0) {
                        kdcVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                ddc ddcVar = kdcVar.a;
                if (ddcVar != null) {
                    ddcVar.r0();
                    break;
                }
                break;
            default:
                ddc ddcVar2 = kdcVar.a;
                if (ddcVar2 != null) {
                    ddcVar2.G();
                    break;
                }
                break;
        }
    }
}
