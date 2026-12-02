// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
