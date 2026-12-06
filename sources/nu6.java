// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class nu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ nu6(yw6 yw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = yw6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        yw6 yw6Var = this.b;
        switch (b) {
            case 0:
                yw6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                yw6Var.x0[z ? 1 : 0] = false;
                yw6Var.y0[z ? 1 : 0] = true;
                yw6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
