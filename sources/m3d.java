// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m3d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ o3d b;
    public final /* synthetic */ n3d c;
    public final /* synthetic */ c3d d;

    public /* synthetic */ m3d(o3d o3dVar, c3d c3dVar, n3d n3dVar) {
        this.b = o3dVar;
        this.d = c3dVar;
        this.c = n3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c3d c3dVar = this.d;
        n3d n3dVar = this.c;
        o3d o3dVar = this.b;
        switch (b) {
            case 0:
                if (c3dVar == null) {
                    if (n3dVar.e == null) {
                        o3dVar.e(n3dVar);
                        break;
                    } else {
                        o3dVar.c(n3dVar);
                        break;
                    }
                } else {
                    o3dVar.a(n3dVar, c3dVar);
                    break;
                }
            default:
                o3dVar.a(n3dVar, c3dVar);
                break;
        }
    }

    public /* synthetic */ m3d(o3d o3dVar, n3d n3dVar, c3d c3dVar) {
        this.b = o3dVar;
        this.c = n3dVar;
        this.d = c3dVar;
    }
}
