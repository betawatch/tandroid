// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rac b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ jac(rac racVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = racVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        rac racVar = this.b;
        switch (b) {
            case 0:
                racVar.s0(bArr);
                break;
            default:
                racVar.B0();
                racVar.W = bArr;
                racVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                rac racVar2 = new rac(9, racVar.V);
                racVar2.I = racVar.I;
                racVar2.H = racVar.H;
                racVar.presentFragment(racVar2, true);
                break;
        }
    }
}
