// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6f b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ d6f(i6f i6fVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = i6fVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                i6fVar.u0(bArr);
                break;
            default:
                i6fVar.E0();
                i6fVar.Y = bArr;
                i6fVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                i6f i6fVar2 = new i6f(9, i6fVar.X);
                i6fVar2.N = i6fVar.N;
                i6fVar2.M = i6fVar.M;
                i6fVar.presentFragment(i6fVar2, true);
                break;
        }
    }
}
