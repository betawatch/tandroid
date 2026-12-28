// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ n61 c;

    public /* synthetic */ m61(o61 o61Var, n61 n61Var, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = n61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        n61 n61Var = this.c;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                o61Var.a.post(new m61(o61Var, n61Var, b2));
                break;
            default:
                o61Var.f0 = false;
                y92 y92Var = o61Var.a;
                y92Var.getMessageObject().N0 = true;
                n61Var.f.clear();
                y92Var.invalidate();
                break;
        }
    }
}
