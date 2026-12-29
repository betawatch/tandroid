// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lq1(int i, yv1 yv1Var, boolean z) {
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
                yv1Var.Bd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    yv1Var.ua();
                    yv1Var.Vc();
                }
                dr2.f(v41.b0(yv1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lq1(yv1 yv1Var, boolean z, int i) {
        this.c = yv1Var;
        this.d = z;
        this.b = i;
    }
}
