// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yo0 b;

    public /* synthetic */ ro0(yo0 yo0Var, byte b) {
        this.a = b;
        this.b = yo0Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        yo0 yo0Var = this.b;
        switch (b) {
            case 0:
                yo0Var.dismiss();
                pl.f3(new po0(yo0Var, (byte) 2), 220L);
                break;
            case 1:
                yo0Var.h2.b(false);
                wn0.j(yo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                yo0Var.e2 = yo0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                yo0Var.a1(true, true);
                yo0Var.Z0(true);
                break;
            case 3:
                yo0Var.dismiss();
                pl.f3(new po0(yo0Var, b2), 220L);
                break;
            case 4:
                yo0Var.h2.b(false);
                wn0.j(yo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = yo0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                yo0Var.a1(true, true);
                break;
            default:
                yo0Var.h2.b(false);
                wn0.j(yo0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
