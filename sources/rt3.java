// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt3 b;
    public final /* synthetic */ ut3 c;

    public /* synthetic */ rt3(tt3 tt3Var, ut3 ut3Var, byte b) {
        this.a = b;
        this.b = tt3Var;
        this.c = ut3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut3 ut3Var = this.c;
        tt3 tt3Var = this.b;
        switch (b) {
            case 0:
                ut3Var.I(tt3Var.a, tt3Var.b);
                break;
            default:
                ut3Var.y(tt3Var.a, tt3Var.b);
                break;
        }
    }
}
