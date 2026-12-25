// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class th2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ th2(bi2 bi2Var, long j, byte b) {
        this.a = b;
        this.b = bi2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bi2 bi2Var = this.b;
        switch (b) {
            case 0:
                bi2Var.n = j;
                bi2Var.r = true;
                bi2Var.k0();
                break;
            default:
                bi2Var.p0(j);
                break;
        }
    }
}
