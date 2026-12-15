// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp0 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp0 b;

    public /* synthetic */ cp0(jp0 jp0Var, byte b) {
        this.a = b;
        this.b = jp0Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                jp0Var.dismiss();
                bm.g3(new ap0(jp0Var, (byte) 2), 220L);
                break;
            case 1:
                jp0Var.h2.b(false);
                ho0.j(jp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                jp0Var.e2 = jp0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                jp0Var.a1(true, true);
                jp0Var.Z0(true);
                break;
            case 3:
                jp0Var.dismiss();
                bm.g3(new ap0(jp0Var, b2), 220L);
                break;
            case 4:
                jp0Var.h2.b(false);
                ho0.j(jp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = jp0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                jp0Var.a1(true, true);
                break;
            default:
                jp0Var.h2.b(false);
                ho0.j(jp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
