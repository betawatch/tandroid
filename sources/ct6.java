// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ct6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ ct6(nv6 nv6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                nv6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                nv6Var.x0[z ? 1 : 0] = false;
                nv6Var.y0[z ? 1 : 0] = true;
                nv6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
