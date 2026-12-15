// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx0 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ hx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                xx0 xx0Var = fy0Var.E;
                if (xx0Var != null) {
                    if (!bool.booleanValue()) {
                        xx0Var.Q = System.currentTimeMillis();
                        xx0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        xx0Var.Q = System.currentTimeMillis();
                        xx0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                bm.f3(new d40(fy0Var, (TLRPC.UserFull) obj, (byte) 21));
                break;
        }
    }
}
