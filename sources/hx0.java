// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx0 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ hx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // zmc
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
