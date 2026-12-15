// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ qhc(vhc vhcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.n0(bArr);
                break;
            default:
                vhcVar.x0();
                vhcVar.V = bArr;
                vhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                vhc vhcVar2 = new vhc(9, vhcVar.U);
                vhcVar2.K = vhcVar.K;
                vhcVar2.J = vhcVar.J;
                vhcVar.presentFragment(vhcVar2, true);
                break;
        }
    }
}
