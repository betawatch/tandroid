// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class e4d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ g4d b;
    public final /* synthetic */ f4d c;
    public final /* synthetic */ u3d d;

    public /* synthetic */ e4d(g4d g4dVar, u3d u3dVar, f4d f4dVar) {
        this.b = g4dVar;
        this.d = u3dVar;
        this.c = f4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u3d u3dVar = this.d;
        f4d f4dVar = this.c;
        g4d g4dVar = this.b;
        switch (b) {
            case 0:
                if (u3dVar == null) {
                    if (f4dVar.e == null) {
                        g4dVar.e(f4dVar);
                        break;
                    } else {
                        g4dVar.c(f4dVar);
                        break;
                    }
                } else {
                    g4dVar.a(f4dVar, u3dVar);
                    break;
                }
            default:
                g4dVar.a(f4dVar, u3dVar);
                break;
        }
    }

    public /* synthetic */ e4d(g4d g4dVar, f4d f4dVar, u3d u3dVar) {
        this.b = g4dVar;
        this.c = f4dVar;
        this.d = u3dVar;
    }
}
