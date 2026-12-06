// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class efc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ efc(lfc lfcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                lfcVar.s0(bArr);
                break;
            default:
                lfcVar.B0();
                lfcVar.W = bArr;
                lfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                lfc lfcVar2 = new lfc(9, lfcVar.V);
                lfcVar2.I = lfcVar.I;
                lfcVar2.H = lfcVar.H;
                lfcVar.presentFragment(lfcVar2, true);
                break;
        }
    }
}
