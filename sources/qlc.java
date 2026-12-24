// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ imc b;

    public /* synthetic */ qlc(imc imcVar, byte b) {
        this.a = b;
        this.b = imcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        imc imcVar = this.b;
        switch (b) {
            case 0:
                if (imcVar.i()) {
                    imcVar.j();
                    break;
                }
                break;
            default:
                ylc ylcVar = imcVar.N;
                ylcVar.H1(true);
                wlc wlcVar = imcVar.y;
                wlcVar.H1(true);
                imcVar.Q.a(true, true);
                cn.Z3(wlcVar);
                cn.Z3(ylcVar);
                break;
        }
    }
}
