// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
