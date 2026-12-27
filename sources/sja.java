// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;

    public /* synthetic */ sja(yja yjaVar, byte b) {
        this.a = b;
        this.b = yjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                yjaVar.Z0(true);
                break;
            case 1:
                yjaVar.e1(true, false);
                break;
            case 2:
                yjaVar.U0();
                break;
            case 3:
                yjaVar.e1(true, false);
                break;
            case 4:
                yjaVar.e1(true, false);
                break;
            case 5:
                yjaVar.e1(true, false);
                break;
            case 6:
                yjaVar.Y1.clear();
                yjaVar.Z1.clear();
                yjaVar.dismiss();
                break;
            default:
                yjaVar.dismiss();
                break;
        }
    }
}
