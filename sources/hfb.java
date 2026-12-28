// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zfb b;
    public final /* synthetic */ bl2 c;

    public /* synthetic */ hfb(zfb zfbVar, bl2 bl2Var, byte b) {
        this.a = b;
        this.b = zfbVar;
        this.c = bl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        byte b = this.a;
        bl2 bl2Var = this.c;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                if (!zfbVar.i) {
                    zfbVar.f = bl2Var;
                    zfbVar.a();
                    Runnable runnable2 = zfbVar.e;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            default:
                if (bl2Var != null) {
                    zfb.M = zfbVar.b;
                    zfb.N = bl2Var;
                }
                if (!zfbVar.i) {
                    zfbVar.f = bl2Var;
                    if (bl2Var != null && (runnable = zfbVar.e) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
