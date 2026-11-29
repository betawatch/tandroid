// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ zv1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ aq1(int i, zv1 zv1Var, boolean z) {
        this.b = i;
        this.c = zv1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        zv1 zv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                zv1Var.hd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    zv1Var.ka();
                    zv1Var.Ec();
                }
                mq2.f(d41.b0(zv1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ aq1(zv1 zv1Var, boolean z, int i) {
        this.c = zv1Var;
        this.d = z;
        this.b = i;
    }
}
