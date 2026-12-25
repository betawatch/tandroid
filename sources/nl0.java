// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nl0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl0 b;

    public /* synthetic */ nl0(wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.b;
        switch (b) {
            case 0:
                hm0 hm0Var = wl0Var.p0;
                gge ggeVar = hm0Var.c;
                if (ggeVar == null) {
                    ggeVar = new em0();
                    hm0Var.c = ggeVar;
                }
                ggeVar.b();
                break;
            default:
                wl0Var.p0.u = false;
                break;
        }
    }
}
