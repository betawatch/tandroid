// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jq1(int i, yv1 yv1Var, boolean z) {
        this.b = i;
        this.c = yv1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        yv1 yv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                yv1Var.zd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    yv1Var.ua();
                    yv1Var.Tc();
                }
                cr2.f(u41.b0(yv1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jq1(yv1 yv1Var, boolean z, int i) {
        this.c = yv1Var;
        this.d = z;
        this.b = i;
    }
}
