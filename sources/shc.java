// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class shc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xhc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ shc(xhc xhcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = xhcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                xhcVar.n0(bArr);
                break;
            default:
                xhcVar.x0();
                xhcVar.V = bArr;
                xhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                xhc xhcVar2 = new xhc(9, xhcVar.U);
                xhcVar2.K = xhcVar.K;
                xhcVar2.J = xhcVar.J;
                xhcVar.presentFragment(xhcVar2, true);
                break;
        }
    }
}
