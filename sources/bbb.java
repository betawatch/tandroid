// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbb b;

    public /* synthetic */ bbb(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dbb dbbVar = this.b;
        switch (b) {
            case 0:
                dbbVar.e();
                break;
            default:
                dbbVar.b();
                break;
        }
    }
}
