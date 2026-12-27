// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5a b;

    public /* synthetic */ i5a(m5a m5aVar, byte b) {
        this.a = b;
        this.b = m5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m5a m5aVar = this.b;
        switch (b) {
            case 0:
                if (m5aVar.W0) {
                    try {
                        if (m5aVar.Z == null) {
                            m5aVar.Z = new jh6();
                        }
                        if (m5aVar.p && m5aVar.Y == null) {
                            m5aVar.Y = new x5a();
                        }
                        if (m5aVar.a0 == null) {
                            m5aVar.a0 = new j7a();
                            break;
                        }
                    } catch (RuntimeException e) {
                        m5aVar.z(e);
                        return;
                    }
                }
                break;
            case 1:
                m5aVar.j();
                break;
            case 2:
                m5aVar.L1 = 0L;
                m5aVar.I();
                break;
            case 3:
                m5aVar.j2 = false;
                if (m5aVar.W0) {
                    if (m5aVar.N0 && m5aVar.z0 != 0) {
                        m5aVar.j();
                        break;
                    } else if (m5aVar.d0 != 0) {
                        m5aVar.g();
                        m5aVar.s();
                        break;
                    }
                }
                break;
            case 4:
                m5aVar.I();
                break;
            default:
                if (m5aVar.z0 != 0) {
                    m5aVar.y0 = true;
                    break;
                }
                break;
        }
    }
}
