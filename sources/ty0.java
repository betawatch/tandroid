// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ty0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz0 b;

    public /* synthetic */ ty0(rz0 rz0Var, byte b) {
        this.a = b;
        this.b = rz0Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        rz0 rz0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                jz0 jz0Var = rz0Var.H;
                if (jz0Var != null) {
                    if (!bool.booleanValue()) {
                        jz0Var.T = System.currentTimeMillis();
                        jz0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        jz0Var.T = System.currentTimeMillis();
                        jz0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                cn.g3(new a30(rz0Var, (TLRPC.UserFull) obj, (byte) 23));
                break;
        }
    }
}
