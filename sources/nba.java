// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sba b;

    public /* synthetic */ nba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                sbaVar.Y0(true);
                break;
            case 1:
                sbaVar.d1(true, false);
                break;
            case 2:
                sbaVar.T0();
                break;
            case 3:
                sbaVar.d1(true, false);
                break;
            case 4:
                sbaVar.d1(true, false);
                break;
            case 5:
                sbaVar.d1(true, false);
                break;
            case 6:
                sbaVar.V1.clear();
                sbaVar.W1.clear();
                sbaVar.dismiss();
                break;
            default:
                sbaVar.dismiss();
                break;
        }
    }
}
