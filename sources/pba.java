// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;

    public /* synthetic */ pba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                ubaVar.Y0(true);
                break;
            case 1:
                ubaVar.d1(true, false);
                break;
            case 2:
                ubaVar.T0();
                break;
            case 3:
                ubaVar.d1(true, false);
                break;
            case 4:
                ubaVar.d1(true, false);
                break;
            case 5:
                ubaVar.d1(true, false);
                break;
            case 6:
                ubaVar.V1.clear();
                ubaVar.W1.clear();
                ubaVar.dismiss();
                break;
            default:
                ubaVar.dismiss();
                break;
        }
    }
}
