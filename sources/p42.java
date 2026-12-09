// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r42 b;

    public /* synthetic */ p42(r42 r42Var, byte b) {
        this.a = b;
        this.b = r42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r42 r42Var = this.b;
        switch (b) {
            case 0:
                if (r42Var.f != null) {
                    r42Var.w = kwb.k(new StringBuilder("+"), r42Var.f.phone, ze8.g());
                    r42Var.s = r42Var.f;
                    bm.f3(new p42(r42Var, (byte) 1));
                    break;
                }
                break;
            default:
                r42Var.c.l(r42Var.w, false);
                break;
        }
    }
}
