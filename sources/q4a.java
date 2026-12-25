// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class q4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u4a b;

    public /* synthetic */ q4a(u4a u4aVar, byte b) {
        this.a = b;
        this.b = u4aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u4a u4aVar = this.b;
        switch (b) {
            case 0:
                if (u4aVar.W0) {
                    try {
                        if (u4aVar.Z == null) {
                            u4aVar.Z = new oh6();
                        }
                        if (u4aVar.p && u4aVar.Y == null) {
                            u4aVar.Y = new f5a();
                        }
                        if (u4aVar.a0 == null) {
                            u4aVar.a0 = new q6a();
                            break;
                        }
                    } catch (RuntimeException e) {
                        u4aVar.z(e);
                        return;
                    }
                }
                break;
            case 1:
                u4aVar.j();
                break;
            case 2:
                u4aVar.L1 = 0L;
                u4aVar.I();
                break;
            case 3:
                u4aVar.j2 = false;
                if (u4aVar.W0) {
                    if (u4aVar.N0 && u4aVar.z0 != 0) {
                        u4aVar.j();
                        break;
                    } else if (u4aVar.d0 != 0) {
                        u4aVar.g();
                        u4aVar.s();
                        break;
                    }
                }
                break;
            case 4:
                u4aVar.I();
                break;
            default:
                if (u4aVar.z0 != 0) {
                    u4aVar.y0 = true;
                    break;
                }
                break;
        }
    }
}
