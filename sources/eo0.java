// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo0 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo0 b;

    public /* synthetic */ eo0(lo0 lo0Var, byte b) {
        this.a = b;
        this.b = lo0Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        lo0 lo0Var = this.b;
        switch (b) {
            case 0:
                lo0Var.dismiss();
                gl.e3(new co0(lo0Var, (byte) 2), 220L);
                break;
            case 1:
                lo0Var.h2.b(false);
                jn0.j(lo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                lo0Var.e2 = lo0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                lo0Var.a1(true, true);
                lo0Var.Z0(true);
                break;
            case 3:
                lo0Var.dismiss();
                gl.e3(new co0(lo0Var, b2), 220L);
                break;
            case 4:
                lo0Var.h2.b(false);
                jn0.j(lo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = lo0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                lo0Var.a1(true, true);
                break;
            default:
                lo0Var.h2.b(false);
                jn0.j(lo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
