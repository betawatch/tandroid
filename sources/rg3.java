// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ rg3(xg3 xg3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = xg3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                xg3Var.h.d(hef.a(interruptedException, -9223372036854775807L));
                break;
            default:
                xg3Var.h.d(new hef(interruptedException));
                break;
        }
    }
}
