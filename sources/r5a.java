// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v5a b;

    public /* synthetic */ r5a(v5a v5aVar, byte b) {
        this.a = b;
        this.b = v5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v5a v5aVar = this.b;
        switch (b) {
            case 0:
                if (v5aVar.W0) {
                    try {
                        if (v5aVar.Z == null) {
                            v5aVar.Z = new qh6();
                        }
                        if (v5aVar.p && v5aVar.Y == null) {
                            v5aVar.Y = new g6a();
                        }
                        if (v5aVar.a0 == null) {
                            v5aVar.a0 = new q7a();
                            break;
                        }
                    } catch (RuntimeException e) {
                        v5aVar.x(e);
                        return;
                    }
                }
                break;
            case 1:
                v5aVar.i();
                break;
            case 2:
                v5aVar.L1 = 0L;
                v5aVar.F();
                break;
            case 3:
                v5aVar.e2 = false;
                if (v5aVar.W0) {
                    if (v5aVar.N0 && v5aVar.z0 != 0) {
                        v5aVar.i();
                        break;
                    } else if (v5aVar.d0 != 0) {
                        v5aVar.g();
                        v5aVar.q();
                        break;
                    }
                }
                break;
            case 4:
                v5aVar.F();
                break;
            default:
                if (v5aVar.z0 != 0) {
                    v5aVar.y0 = true;
                    break;
                }
                break;
        }
    }
}
