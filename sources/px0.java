// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class px0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ px0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // ubf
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
                nm.h3(new j20(ny0Var, (l2d) obj, (byte) 23));
                break;
        }
    }
}
