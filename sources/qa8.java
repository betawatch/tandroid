// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class qa8 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb8 b;

    public /* synthetic */ qa8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.getClass();
                xb8Var.o3 = ((Long) obj).longValue();
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null) {
                    wa8Var.R(true);
                    xb8Var.F1.S2();
                }
                xb8Var.b0(true);
                break;
            default:
                osd osdVar = (osd) obj;
                if (osdVar != null) {
                    xb8Var.m3 = osdVar;
                    gg7.w1(xb8Var.g2).I0().G(xb8Var.f1, osdVar, new i75(xb8Var, osdVar, (byte) 22));
                    break;
                } else {
                    efb efbVar = xb8Var.n0;
                    if (efbVar != null) {
                        efbVar.n1 = false;
                        efbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
