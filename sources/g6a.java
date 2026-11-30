// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l6a b;

    public /* synthetic */ g6a(l6a l6aVar, byte b) {
        this.a = b;
        this.b = l6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                l6aVar.e1(true);
                break;
            case 1:
                l6aVar.j1(true, false);
                break;
            case 2:
                l6aVar.Z0();
                break;
            case 3:
                l6aVar.j1(true, false);
                break;
            case 4:
                l6aVar.j1(true, false);
                break;
            case 5:
                l6aVar.j1(true, false);
                break;
            case 6:
                l6aVar.Z1.clear();
                l6aVar.a2.clear();
                l6aVar.dismiss();
                break;
            default:
                l6aVar.dismiss();
                break;
        }
    }
}
