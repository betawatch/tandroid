// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;

    public /* synthetic */ g5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.e1(true);
                break;
            case 1:
                l5aVar.j1(true, false);
                break;
            case 2:
                l5aVar.Z0();
                break;
            case 3:
                l5aVar.j1(true, false);
                break;
            case 4:
                l5aVar.j1(true, false);
                break;
            case 5:
                l5aVar.j1(true, false);
                break;
            case 6:
                l5aVar.Z1.clear();
                l5aVar.a2.clear();
                l5aVar.dismiss();
                break;
            default:
                l5aVar.dismiss();
                break;
        }
    }
}
