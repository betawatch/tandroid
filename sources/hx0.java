// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx0 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ hx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // cnc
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
