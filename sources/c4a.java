// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g4a b;

    public /* synthetic */ c4a(g4a g4aVar, byte b) {
        this.a = b;
        this.b = g4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g4a g4aVar = this.b;
        switch (b) {
            case 0:
                if (g4aVar.W0) {
                    try {
                        if (g4aVar.Z == null) {
                            g4aVar.Z = new hg6();
                        }
                        if (g4aVar.p && g4aVar.Y == null) {
                            g4aVar.Y = new r4a();
                        }
                        if (g4aVar.a0 == null) {
                            g4aVar.a0 = new c6a();
                            break;
                        }
                    } catch (RuntimeException e) {
                        g4aVar.w(e);
                        return;
                    }
                }
                break;
            case 1:
                g4aVar.h();
                break;
            case 2:
                g4aVar.K1 = 0L;
                g4aVar.E();
                break;
            case 3:
                g4aVar.d2 = false;
                if (g4aVar.W0) {
                    if (g4aVar.N0 && g4aVar.z0 != 0) {
                        g4aVar.h();
                        break;
                    } else if (g4aVar.d0 != 0) {
                        g4aVar.f();
                        g4aVar.p();
                        break;
                    }
                }
                break;
            case 4:
                g4aVar.E();
                break;
            default:
                if (g4aVar.z0 != 0) {
                    g4aVar.y0 = true;
                    break;
                }
                break;
        }
    }
}
