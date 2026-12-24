// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lkc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ gkc(lkc lkcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = lkcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                lkcVar.m0(bArr);
                break;
            default:
                lkcVar.x0();
                lkcVar.V = bArr;
                lkcVar.getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                lkc lkcVar2 = new lkc(9, lkcVar.U);
                lkcVar2.K = lkcVar.K;
                lkcVar2.J = lkcVar.J;
                lkcVar.presentFragment(lkcVar2, true);
                break;
        }
    }
}
