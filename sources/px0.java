// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class px0 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ px0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                fy0 fy0Var = ny0Var.H;
                if (fy0Var != null) {
                    if (!bool.booleanValue()) {
                        fy0Var.T = System.currentTimeMillis();
                        fy0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        fy0Var.T = System.currentTimeMillis();
                        fy0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                nm.h3(new j20(ny0Var, (rzc) obj, (byte) 23));
                break;
        }
    }
}
