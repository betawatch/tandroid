// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t82 implements te, bg7, yf7, me6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b92 b;

    public /* synthetic */ t82(b92 b92Var, byte b) {
        this.a = b;
        this.b = b92Var;
    }

    @Override // me6
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        zkb zkbVar = new zkb();
        zkbVar.address = fecVar.address;
        zkbVar.geo_point = fecVar.geo;
        b92 b92Var = this.b;
        nlb nlbVar = b92Var.C0;
        nlbVar.location = zkbVar;
        nlbVar.flags |= 32768;
        b92Var.C0(false, true);
        b92Var.getMessagesController().h3(0, b92Var.A0, true);
    }

    @Override // yf7
    public final void o(boolean z) {
        boolean S1 = pm.S1();
        int i = jq7.s;
        b92 b92Var = this.b;
        if (S1) {
            b92Var.getNotificationCenter().k(i, Long.valueOf(-b92Var.A0));
        } else {
            b92Var.getNotificationCenter().k(i, new Object[0]);
        }
        b92Var.finishFragment();
        b92Var.getNotificationCenter().k(jq7.L2, Long.valueOf(-b92Var.B0.id), null, b92Var.B0, Boolean.valueOf(z));
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        b92 b92Var = this.b;
        switch (b) {
            case 0:
                b92Var.w0();
                break;
            case 1:
                b92Var.finishFragment();
                break;
            case 2:
                b92Var.w0();
                break;
            default:
                b92Var.finishFragment();
                break;
        }
    }

    @Override // bg7
    public final void run(long j) {
        byte b = this.a;
        b92 b92Var = this.b;
        switch (b) {
            case 4:
                b92Var.G0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    b92Var.A0 = j;
                    b92Var.B0 = b92Var.getMessagesController().O0(Long.valueOf(j));
                    b92Var.S0 = false;
                    nlb nlbVar = b92Var.C0;
                    if (nlbVar != null) {
                        nlbVar.hidden_prehistory = true;
                    }
                    b92Var.w0();
                    break;
                } else {
                    b92Var.S0 = false;
                    break;
                }
        }
    }
}
