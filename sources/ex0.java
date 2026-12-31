// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ex0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy0 b;

    public /* synthetic */ ex0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ux0 ux0Var = cy0Var.H;
                if (ux0Var != null) {
                    if (!bool.booleanValue()) {
                        ux0Var.T = System.currentTimeMillis();
                        ux0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        ux0Var.T = System.currentTimeMillis();
                        ux0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                pm.h3(new e20(cy0Var, (t8d) obj, (byte) 23));
                break;
        }
    }
}
