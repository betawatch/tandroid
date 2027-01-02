// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class en2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ en2(kn2 kn2Var, long j, byte b) {
        this.a = b;
        this.b = kn2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        kn2 kn2Var = this.b;
        switch (b) {
            case 0:
                kn2Var.g0(j);
                break;
            default:
                kn2Var.presentFragment(ku1.ra(j));
                break;
        }
    }
}
