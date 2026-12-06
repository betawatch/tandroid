// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kr1 extends p11 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ int e;
    public final /* synthetic */ qd2 f;
    public final /* synthetic */ gw1 g;

    public /* synthetic */ kr1(gw1 gw1Var, int i, qd2 qd2Var, byte b) {
        this.d = b;
        this.g = gw1Var;
        this.e = i;
        this.f = qd2Var;
    }

    @Override // p11
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ul.f3(new ne((Object) this, this.e, (byte) 16), 240L);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    ul.f3(new ne((Object) this, this.e, (byte) 18), 240L);
                    break;
                }
                break;
            default:
                if (!z) {
                    ul.f3(new ne((Object) this, this.e, (byte) 19), 240L);
                    break;
                }
                break;
        }
    }

    @Override // p11
    public final void d() {
        byte b = this.d;
        qd2 qd2Var = this.f;
        int i = this.e;
        gw1 gw1Var = this.g;
        switch (b) {
            case 0:
                gw1Var.uc = i;
                gw1Var.vc = 6;
                qd2Var.invalidate();
                break;
            case 1:
                gw1Var.uc = i;
                gw1Var.vc = 5;
                gw1Var.xc = null;
                qd2Var.invalidate();
                break;
            default:
                gw1Var.uc = i;
                gw1Var.vc = 7;
                qd2Var.invalidate();
                break;
        }
    }
}
