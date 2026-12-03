// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j42 b;

    public /* synthetic */ h42(j42 j42Var, byte b) {
        this.a = b;
        this.b = j42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j42 j42Var = this.b;
        switch (b) {
            case 0:
                if (j42Var.f != null) {
                    j42Var.w = zzb.k(new StringBuilder("+"), j42Var.f.phone, fc8.g());
                    j42Var.s = j42Var.f;
                    pl.e3(new h42(j42Var, (byte) 1));
                    break;
                }
                break;
            default:
                j42Var.c.l(j42Var.w, false);
                break;
        }
    }
}
