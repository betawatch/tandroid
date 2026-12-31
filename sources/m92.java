// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class m92 implements te, qi7, ni7, rg6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u92 b;

    public /* synthetic */ m92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override // rg6
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        ypb ypbVar = new ypb();
        ypbVar.address = mfcVar.address;
        ypbVar.geo_point = mfcVar.geo;
        u92 u92Var = this.b;
        lqb lqbVar = u92Var.C0;
        lqbVar.location = ypbVar;
        lqbVar.flags |= 32768;
        u92Var.B0(false, true);
        u92Var.getMessagesController().h3(0, u92Var.A0, true);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.v0();
                break;
            case 1:
                u92Var.finishFragment();
                break;
            case 2:
                u92Var.v0();
                break;
            default:
                u92Var.finishFragment();
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 4:
                u92Var.F0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    u92Var.A0 = j;
                    u92Var.B0 = u92Var.getMessagesController().O0(Long.valueOf(j));
                    u92Var.S0 = false;
                    lqb lqbVar = u92Var.C0;
                    if (lqbVar != null) {
                        lqbVar.hidden_prehistory = true;
                    }
                    u92Var.v0();
                    break;
                } else {
                    u92Var.S0 = false;
                    break;
                }
        }
    }

    @Override // ni7
    public final void s(boolean z) {
        boolean S1 = pm.S1();
        int i = ws7.s;
        u92 u92Var = this.b;
        if (S1) {
            u92Var.getNotificationCenter().k(i, Long.valueOf(-u92Var.A0));
        } else {
            u92Var.getNotificationCenter().k(i, new Object[0]);
        }
        u92Var.finishFragment();
        u92Var.getNotificationCenter().k(ws7.L2, Long.valueOf(-u92Var.B0.id), null, u92Var.B0, Boolean.valueOf(z));
    }
}
