// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq0 b;

    public /* synthetic */ rq0(yq0 yq0Var, byte b) {
        this.a = b;
        this.b = yq0Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        yq0 yq0Var = this.b;
        switch (b) {
            case 0:
                yq0Var.dismiss();
                cn.h3(new pq0(yq0Var, (byte) 2), 220L);
                break;
            case 1:
                yq0Var.k2.b(false);
                wp0.j(yq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                yq0Var.h2 = yq0Var.S1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                yq0Var.b1(true, true);
                yq0Var.a1(true);
                break;
            case 3:
                yq0Var.dismiss();
                cn.h3(new pq0(yq0Var, b2), 220L);
                break;
            case 4:
                yq0Var.k2.b(false);
                wp0.j(yq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = yq0Var.Z1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                yq0Var.b1(true, true);
                break;
            default:
                yq0Var.k2.b(false);
                wp0.j(yq0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
