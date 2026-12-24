// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uy0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz0 b;

    public /* synthetic */ uy0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                kz0 kz0Var = sz0Var.H;
                if (kz0Var != null) {
                    if (!bool.booleanValue()) {
                        kz0Var.T = System.currentTimeMillis();
                        kz0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        kz0Var.T = System.currentTimeMillis();
                        kz0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                cn.g3(new a30(sz0Var, (TLRPC.UserFull) obj, (byte) 23));
                break;
        }
    }
}
