// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ncc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ ncc(ucc uccVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = uccVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.s0(bArr);
                break;
            default:
                uccVar.B0();
                uccVar.W = bArr;
                uccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                ucc uccVar2 = new ucc(9, uccVar.V);
                uccVar2.I = uccVar.I;
                uccVar2.H = uccVar.H;
                uccVar.presentFragment(uccVar2, true);
                break;
        }
    }
}
