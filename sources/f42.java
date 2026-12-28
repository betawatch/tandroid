// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h42 b;

    public /* synthetic */ f42(h42 h42Var, byte b) {
        this.a = b;
        this.b = h42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h42 h42Var = this.b;
        switch (b) {
            case 0:
                if (h42Var.f != null) {
                    h42Var.w = emb.l(new StringBuilder("+"), h42Var.f.phone, sf8.g());
                    h42Var.s = h42Var.f;
                    nm.h3(new f42(h42Var, (byte) 1));
                    break;
                }
                break;
            default:
                h42Var.c.l(h42Var.w, false);
                break;
        }
    }
}
