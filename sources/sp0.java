// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp0 b;

    public /* synthetic */ sp0(zp0 zp0Var, byte b) {
        this.a = b;
        this.b = zp0Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        zp0 zp0Var = this.b;
        switch (b) {
            case 0:
                zp0Var.dismiss();
                cm.g3(new qp0(zp0Var, (byte) 2), 220L);
                break;
            case 1:
                zp0Var.k2.b(false);
                xo0.j(zp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                zp0Var.h2 = zp0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                zp0Var.a1(true, true);
                zp0Var.Z0(true);
                break;
            case 3:
                zp0Var.dismiss();
                cm.g3(new qp0(zp0Var, b2), 220L);
                break;
            case 4:
                zp0Var.k2.b(false);
                xo0.j(zp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = zp0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                zp0Var.a1(true, true);
                break;
            default:
                zp0Var.k2.b(false);
                xo0.j(zp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
