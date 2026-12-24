// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                mhe mheVar = hm0Var.c;
                if (mheVar == null) {
                    mheVar = new em0();
                    hm0Var.c = mheVar;
                }
                mheVar.b();
                break;
            default:
                wl0Var.p0.u = false;
                break;
        }
    }
}
