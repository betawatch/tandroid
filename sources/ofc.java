// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ofc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ ofc(tfc tfcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = tfcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                tfcVar.n0(bArr);
                break;
            default:
                tfcVar.x0();
                tfcVar.V = bArr;
                tfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                tfc tfcVar2 = new tfc(9, tfcVar.U);
                tfcVar2.K = tfcVar.K;
                tfcVar2.J = tfcVar.J;
                tfcVar.presentFragment(tfcVar2, true);
                break;
        }
    }
}
