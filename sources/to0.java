// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap0 b;

    public /* synthetic */ to0(ap0 ap0Var, byte b) {
        this.a = b;
        this.b = ap0Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        ap0 ap0Var = this.b;
        switch (b) {
            case 0:
                ap0Var.dismiss();
                hm.d3(new ro0(ap0Var, (byte) 2), 220L);
                break;
            case 1:
                ap0Var.l2.b(false);
                yn0.j(ap0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                ap0Var.i2 = ap0Var.T1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                ap0Var.g1(true, true);
                ap0Var.f1(true);
                break;
            case 3:
                ap0Var.dismiss();
                hm.d3(new ro0(ap0Var, b2), 220L);
                break;
            case 4:
                ap0Var.l2.b(false);
                yn0.j(ap0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = ap0Var.a2;
                arrayList.clear();
                arrayList.addAll((List) obj);
                ap0Var.g1(true, true);
                break;
            default:
                ap0Var.l2.b(false);
                yn0.j(ap0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
