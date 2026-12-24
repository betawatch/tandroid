// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class osc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ usc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ osc(usc uscVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = uscVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                uscVar.t0(bArr);
                break;
            default:
                uscVar.E0();
                uscVar.Y = bArr;
                uscVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                usc uscVar2 = new usc(9, uscVar.X);
                uscVar2.N = uscVar.N;
                uscVar2.M = uscVar.M;
                uscVar.presentFragment(uscVar2, true);
                break;
        }
    }
}
