// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ohc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ thc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ ohc(thc thcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = thcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.n0(bArr);
                break;
            default:
                thcVar.x0();
                thcVar.V = bArr;
                thcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                thc thcVar2 = new thc(9, thcVar.U);
                thcVar2.K = thcVar.K;
                thcVar2.J = thcVar.J;
                thcVar.presentFragment(thcVar2, true);
                break;
        }
    }
}
