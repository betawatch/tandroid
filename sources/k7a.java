// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7a b;

    public /* synthetic */ k7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                p7aVar.Y0(true);
                break;
            case 1:
                p7aVar.d1(true, false);
                break;
            case 2:
                p7aVar.T0();
                break;
            case 3:
                p7aVar.d1(true, false);
                break;
            case 4:
                p7aVar.d1(true, false);
                break;
            case 5:
                p7aVar.d1(true, false);
                break;
            case 6:
                p7aVar.V1.clear();
                p7aVar.W1.clear();
                p7aVar.dismiss();
                break;
            default:
                p7aVar.dismiss();
                break;
        }
    }
}
