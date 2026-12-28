// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class k75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h24 b;
    public final /* synthetic */ int c;

    public /* synthetic */ k75(h24 h24Var, int i, byte b) {
        this.a = b;
        this.b = h24Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h24 h24Var = this.b;
        switch (b) {
            case 0:
                o27 o27Var = ((m75) ((bl2) h24Var.f).d).d;
                if (o27Var != null) {
                    o27Var.j(i);
                    break;
                }
                break;
            default:
                o27 o27Var2 = ((m75) ((bl2) h24Var.f).d).d;
                if (o27Var2 != null) {
                    o27Var2.k(i);
                    break;
                }
                break;
        }
    }
}
