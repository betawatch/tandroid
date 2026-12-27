// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class py0 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ py0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                fz0 fz0Var = nz0Var.H;
                if (fz0Var != null) {
                    if (!bool.booleanValue()) {
                        fz0Var.T = System.currentTimeMillis();
                        fz0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        fz0Var.T = System.currentTimeMillis();
                        fz0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                an.h3(new y20(nz0Var, (TLRPC.UserFull) obj, (byte) 23));
                break;
        }
    }
}
