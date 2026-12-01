// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o7a b;

    public /* synthetic */ j7a(o7a o7aVar, byte b) {
        this.a = b;
        this.b = o7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                o7aVar.Y0(true);
                break;
            case 1:
                o7aVar.d1(true, false);
                break;
            case 2:
                o7aVar.T0();
                break;
            case 3:
                o7aVar.d1(true, false);
                break;
            case 4:
                o7aVar.d1(true, false);
                break;
            case 5:
                o7aVar.d1(true, false);
                break;
            case 6:
                o7aVar.V1.clear();
                o7aVar.W1.clear();
                o7aVar.dismiss();
                break;
            default:
                o7aVar.dismiss();
                break;
        }
    }
}
