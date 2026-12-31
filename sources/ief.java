// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ief implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nef b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ ief(nef nefVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = nefVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                nefVar.t0(bArr);
                break;
            default:
                nefVar.D0();
                nefVar.Y = bArr;
                nefVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                nef nefVar2 = new nef(9, nefVar.X);
                nefVar2.N = nefVar.N;
                nefVar2.M = nefVar.M;
                nefVar.presentFragment(nefVar2, true);
                break;
        }
    }
}
