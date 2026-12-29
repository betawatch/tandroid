// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g18 b;

    public /* synthetic */ d18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                g18Var.k0();
                break;
            default:
                g18Var.j0();
                break;
        }
    }
}
