// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp0 b;

    public /* synthetic */ cp0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                rp0Var.a(null);
                break;
            default:
                nm.h3(new cp0(rp0Var, (byte) 0));
                break;
        }
    }
}
