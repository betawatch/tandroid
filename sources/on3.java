// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class on3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn3 b;

    public /* synthetic */ on3(sn3 sn3Var, byte b) {
        this.a = b;
        this.b = sn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn3 sn3Var = this.b;
        switch (b) {
            case 0:
                sn3Var.X(false);
                break;
            default:
                sn3Var.O(true);
                break;
        }
    }
}
