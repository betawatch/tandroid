// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sbe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ybe b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ sbe(ybe ybeVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = ybeVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                ybeVar.u0(bArr);
                break;
            default:
                ybeVar.E0();
                ybeVar.Y = bArr;
                ybeVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                ybe ybeVar2 = new ybe(9, ybeVar.X);
                ybeVar2.N = ybeVar.N;
                ybeVar2.M = ybeVar.M;
                ybeVar.presentFragment(ybeVar2, true);
                break;
        }
    }
}
