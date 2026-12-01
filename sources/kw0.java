// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
