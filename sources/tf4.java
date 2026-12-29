// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag4 b;
    public final /* synthetic */ zf4 c;

    public /* synthetic */ tf4(ag4 ag4Var, zf4 zf4Var, byte b) {
        this.a = b;
        this.b = ag4Var;
        this.c = zf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf4 zf4Var = this.c;
        ag4 ag4Var = this.b;
        switch (b) {
            case 0:
                ag4Var.n(zf4Var, null);
                zf4Var.f.freeResources();
                break;
            default:
                zf4Var.m = null;
                ag4Var.E0.remove(zf4Var);
                zf4Var.l = true;
                break;
        }
    }
}
