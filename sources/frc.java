// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class frc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lrc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ frc(lrc lrcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = lrcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                lrcVar.t0(bArr);
                break;
            default:
                lrcVar.E0();
                lrcVar.Y = bArr;
                lrcVar.getMessagesController().B4(0L, "VALIDATE_PASSWORD");
                lrc lrcVar2 = new lrc(9, lrcVar.X);
                lrcVar2.N = lrcVar.N;
                lrcVar2.M = lrcVar.M;
                lrcVar.presentFragment(lrcVar2, true);
                break;
        }
    }
}
