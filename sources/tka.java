// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yka b;

    public /* synthetic */ tka(yka ykaVar, byte b) {
        this.a = b;
        this.b = ykaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                ykaVar.Z0(true);
                break;
            case 1:
                ykaVar.e1(true, false);
                break;
            case 2:
                ykaVar.U0();
                break;
            case 3:
                ykaVar.e1(true, false);
                break;
            case 4:
                ykaVar.e1(true, false);
                break;
            case 5:
                ykaVar.e1(true, false);
                break;
            case 6:
                ykaVar.Y1.clear();
                ykaVar.Z1.clear();
                ykaVar.dismiss();
                break;
            default:
                ykaVar.dismiss();
                break;
        }
    }
}
