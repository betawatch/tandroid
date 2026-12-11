// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ hw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hq1(int i, hw1 hw1Var, boolean z) {
        this.b = i;
        this.c = hw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        hw1 hw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                hw1Var.jd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    hw1Var.ka();
                    hw1Var.Fc();
                }
                fr2.f(m41.b0(hw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ hq1(hw1 hw1Var, boolean z, int i) {
        this.c = hw1Var;
        this.d = z;
        this.b = i;
    }
}
