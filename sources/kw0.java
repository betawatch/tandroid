// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kw0 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix0 b;

    public /* synthetic */ kw0(ix0 ix0Var, byte b) {
        this.a = b;
        this.b = ix0Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        ix0 ix0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ax0 ax0Var = ix0Var.E;
                if (ax0Var != null) {
                    if (!bool.booleanValue()) {
                        ax0Var.Q = System.currentTimeMillis();
                        ax0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        ax0Var.Q = System.currentTimeMillis();
                        ax0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                gl.d3(new j30(ix0Var, (TLRPC.UserFull) obj, (byte) 20));
                break;
        }
    }
}
