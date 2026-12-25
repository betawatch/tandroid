// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class is2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ is2(os2 os2Var, long j, byte b) {
        this.a = b;
        this.b = os2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                os2Var.h0(j);
                break;
            default:
                os2Var.presentFragment(wx1.oa(j));
                break;
        }
    }
}
