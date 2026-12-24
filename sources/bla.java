// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gla b;

    public /* synthetic */ bla(gla glaVar, byte b) {
        this.a = b;
        this.b = glaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                glaVar.Z0(true);
                break;
            case 1:
                glaVar.e1(true, false);
                break;
            case 2:
                glaVar.U0();
                break;
            case 3:
                glaVar.e1(true, false);
                break;
            case 4:
                glaVar.e1(true, false);
                break;
            case 5:
                glaVar.e1(true, false);
                break;
            case 6:
                glaVar.Y1.clear();
                glaVar.Z1.clear();
                glaVar.dismiss();
                break;
            default:
                glaVar.dismiss();
                break;
        }
    }
}
