// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pva b;

    public /* synthetic */ sy0(pva pvaVar, byte b) {
        this.a = b;
        this.b = pvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pva pvaVar = this.b;
        switch (b) {
            case 0:
                pvaVar.a(true);
                break;
            case 1:
                pvaVar.a(true);
                break;
            case 2:
                pvaVar.a(true);
                break;
            case 3:
                if (!pvaVar.L && pvaVar.c0) {
                    pvaVar.e();
                    break;
                }
                break;
            default:
                pvaVar.a(true);
                break;
        }
    }
}
