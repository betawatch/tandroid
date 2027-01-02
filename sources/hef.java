// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hef implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mef b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ hef(mef mefVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = mefVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        mef mefVar = this.b;
        switch (b) {
            case 0:
                mefVar.u0(bArr);
                break;
            default:
                mefVar.E0();
                mefVar.Y = bArr;
                mefVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                mef mefVar2 = new mef(9, mefVar.X);
                mefVar2.N = mefVar.N;
                mefVar2.M = mefVar.M;
                mefVar.presentFragment(mefVar2, true);
                break;
        }
    }
}
