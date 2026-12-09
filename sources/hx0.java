// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ hx0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // glc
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
                bm.f3(new f40(fy0Var, (TLRPC.UserFull) obj, (byte) 21));
                break;
        }
    }
}
