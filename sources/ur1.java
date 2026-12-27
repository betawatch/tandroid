// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ rx1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ur1(int i, rx1 rx1Var, boolean z) {
        this.b = i;
        this.c = rx1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        rx1 rx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                rx1Var.zd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    rx1Var.ua();
                    rx1Var.Tc();
                }
                rt2.f(x51.b0(rx1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ur1(rx1 rx1Var, boolean z, int i) {
        this.c = rx1Var;
        this.d = z;
        this.b = i;
    }
}
