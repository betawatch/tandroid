// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class op2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ op2(up2 up2Var, long j, byte b) {
        this.a = b;
        this.b = up2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        up2 up2Var = this.b;
        switch (b) {
            case 0:
                up2Var.i0(j);
                break;
            default:
                up2Var.presentFragment(yv1.ra(j));
                break;
        }
    }
}
