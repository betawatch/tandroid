// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo0 b;

    public /* synthetic */ qo0(xo0 xo0Var, byte b) {
        this.a = b;
        this.b = xo0Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        xo0 xo0Var = this.b;
        switch (b) {
            case 0:
                xo0Var.dismiss();
                ol.e3(new oo0(xo0Var, (byte) 2), 220L);
                break;
            case 1:
                xo0Var.h2.b(false);
                vn0.j(xo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                xo0Var.e2 = xo0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                xo0Var.a1(true, true);
                xo0Var.Z0(true);
                break;
            case 3:
                xo0Var.dismiss();
                ol.e3(new oo0(xo0Var, b2), 220L);
                break;
            case 4:
                xo0Var.h2.b(false);
                vn0.j(xo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = xo0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                xo0Var.a1(true, true);
                break;
            default:
                xo0Var.h2.b(false);
                vn0.j(xo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
