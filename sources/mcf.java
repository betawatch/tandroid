// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class mcf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cj9 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ mcf(cj9 cj9Var, int i, long j) {
        this.b = cj9Var;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        cj9 cj9Var = this.b;
        switch (b) {
            case 0:
                pcf pcfVar = (pcf) cj9Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) pcfVar).a.s;
                al R = ic3Var.R((a67) ic3Var.d.e);
                ic3Var.V(R, 1018, new ec3(R, i, j));
                break;
            default:
                pcf pcfVar2 = (pcf) cj9Var.c;
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) pcfVar2).a.s;
                al R2 = ic3Var2.R((a67) ic3Var2.d.e);
                ic3Var2.V(R2, 1021, new ec3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ mcf(cj9 cj9Var, long j, int i) {
        this.b = cj9Var;
        this.c = j;
        this.d = i;
    }
}
