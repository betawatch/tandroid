// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rh2 implements bo6, mua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sh2 b;

    public /* synthetic */ rh2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override // bo6
    public final boolean c(co6 co6Var, boolean z) {
        wh2 wh2Var = this.b.d;
        return wh2Var.i0(wh2Var.a.E(((Integer) co6Var.getTag()).intValue()), !z, co6Var);
    }

    @Override // mua
    public final void j(int i) {
        byte b = this.a;
        boolean z = true;
        sh2 sh2Var = this.b;
        switch (b) {
            case 1:
                wh2 wh2Var = sh2Var.d;
                if (wh2Var.r != null) {
                    int i2 = wh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    wh2Var.p1 = i;
                    if (z) {
                        qh2 A0 = wh2Var.A0();
                        wh2Var.F0();
                        wh2Var.D0(A0);
                    }
                    wh2Var.a.g(wh2Var.P0);
                    break;
                }
                break;
            default:
                sh2Var.d.s1 = i + 1;
                break;
        }
    }

    @Override // mua
    public final void n() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
