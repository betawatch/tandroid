// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l2f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q2f b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ l2f(q2f q2fVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = q2fVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                q2fVar.u0(bArr);
                break;
            default:
                q2fVar.E0();
                q2fVar.Y = bArr;
                q2fVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                q2f q2fVar2 = new q2f(9, q2fVar.X);
                q2fVar2.N = q2fVar.N;
                q2fVar2.M = q2fVar.M;
                q2fVar.presentFragment(q2fVar2, true);
                break;
        }
    }
}
