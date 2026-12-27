// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4a b;

    public /* synthetic */ j4a(n4a n4aVar, byte b) {
        this.a = b;
        this.b = n4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n4a n4aVar = this.b;
        switch (b) {
            case 0:
                if (n4aVar.W0) {
                    try {
                        if (n4aVar.Z == null) {
                            n4aVar.Z = new hh6();
                        }
                        if (n4aVar.p && n4aVar.Y == null) {
                            n4aVar.Y = new y4a();
                        }
                        if (n4aVar.a0 == null) {
                            n4aVar.a0 = new k6a();
                            break;
                        }
                    } catch (RuntimeException e) {
                        n4aVar.z(e);
                        return;
                    }
                }
                break;
            case 1:
                n4aVar.j();
                break;
            case 2:
                n4aVar.L1 = 0L;
                n4aVar.I();
                break;
            case 3:
                n4aVar.j2 = false;
                if (n4aVar.W0) {
                    if (n4aVar.N0 && n4aVar.z0 != 0) {
                        n4aVar.j();
                        break;
                    } else if (n4aVar.d0 != 0) {
                        n4aVar.g();
                        n4aVar.s();
                        break;
                    }
                }
                break;
            case 4:
                n4aVar.I();
                break;
            default:
                if (n4aVar.z0 != 0) {
                    n4aVar.y0 = true;
                    break;
                }
                break;
        }
    }
}
