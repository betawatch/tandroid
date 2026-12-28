// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class paa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ waa b;

    public /* synthetic */ paa(waa waaVar, byte b) {
        this.a = b;
        this.b = waaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                waaVar.Z0(true);
                break;
            case 1:
                waaVar.e1(true, false);
                break;
            case 2:
                waaVar.U0();
                break;
            case 3:
                waaVar.e1(true, false);
                break;
            case 4:
                waaVar.e1(true, false);
                break;
            case 5:
                waaVar.e1(true, false);
                break;
            case 6:
                waaVar.Y1.clear();
                waaVar.Z1.clear();
                waaVar.dismiss();
                break;
            default:
                waaVar.dismiss();
                break;
        }
    }
}
