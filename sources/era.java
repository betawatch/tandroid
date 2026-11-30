// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class era implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gra b;

    public /* synthetic */ era(gra graVar, byte b) {
        this.a = b;
        this.b = graVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gra graVar = this.b;
        switch (b) {
            case 0:
                graVar.W0 = false;
                if (!graVar.Z0 && graVar.X0) {
                    graVar.x(true);
                    break;
                }
                break;
            case 1:
                graVar.W0 = false;
                break;
            case 2:
                graVar.Z0 = false;
                if (!graVar.W0 && graVar.X0) {
                    graVar.x(true);
                    break;
                }
                break;
            default:
                graVar.Z0 = false;
                break;
        }
    }
}
