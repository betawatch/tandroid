// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gae implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mae b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ gae(mae maeVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = maeVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        mae maeVar = this.b;
        switch (b) {
            case 0:
                maeVar.u0(bArr);
                break;
            default:
                maeVar.E0();
                maeVar.Y = bArr;
                maeVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                mae maeVar2 = new mae(9, maeVar.X);
                maeVar2.N = maeVar.N;
                maeVar2.M = maeVar.M;
                maeVar.presentFragment(maeVar2, true);
                break;
        }
    }
}
