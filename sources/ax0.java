// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ax0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ ax0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                qx0 qx0Var = xx0Var.H;
                if (qx0Var != null) {
                    if (!bool.booleanValue()) {
                        qx0Var.T = System.currentTimeMillis();
                        qx0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        qx0Var.T = System.currentTimeMillis();
                        qx0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                pm.h3(new d20(xx0Var, (x8d) obj, (byte) 23));
                break;
        }
    }
}
