// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class t3d implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ v3d b;
    public final /* synthetic */ u3d c;
    public final /* synthetic */ j3d d;

    public /* synthetic */ t3d(v3d v3dVar, j3d j3dVar, u3d u3dVar) {
        this.b = v3dVar;
        this.d = j3dVar;
        this.c = u3dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j3d j3dVar = this.d;
        u3d u3dVar = this.c;
        v3d v3dVar = this.b;
        switch (b) {
            case 0:
                if (j3dVar == null) {
                    if (u3dVar.e == null) {
                        v3dVar.e(u3dVar);
                        break;
                    } else {
                        v3dVar.c(u3dVar);
                        break;
                    }
                } else {
                    v3dVar.a(u3dVar, j3dVar);
                    break;
                }
            default:
                v3dVar.a(u3dVar, j3dVar);
                break;
        }
    }

    public /* synthetic */ t3d(v3d v3dVar, u3d u3dVar, j3d j3dVar) {
        this.b = v3dVar;
        this.c = u3dVar;
        this.d = j3dVar;
    }
}
