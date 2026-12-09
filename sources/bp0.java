// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp0 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip0 b;

    public /* synthetic */ bp0(ip0 ip0Var, byte b) {
        this.a = b;
        this.b = ip0Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ip0 ip0Var = this.b;
        switch (b) {
            case 0:
                ip0Var.dismiss();
                bm.g3(new zo0(ip0Var, (byte) 2), 220L);
                break;
            case 1:
                ip0Var.h2.b(false);
                go0.j(ip0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                ip0Var.e2 = ip0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                ip0Var.a1(true, true);
                ip0Var.Z0(true);
                break;
            case 3:
                ip0Var.dismiss();
                bm.g3(new zo0(ip0Var, b2), 220L);
                break;
            case 4:
                ip0Var.h2.b(false);
                go0.j(ip0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = ip0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                ip0Var.a1(true, true);
                break;
            default:
                ip0Var.h2.b(false);
                go0.j(ip0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
