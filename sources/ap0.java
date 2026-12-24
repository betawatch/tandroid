// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hp0 b;

    public /* synthetic */ ap0(hp0 hp0Var, byte b) {
        this.a = b;
        this.b = hp0Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                hp0Var.dismiss();
                bm.h3(new yo0(hp0Var, (byte) 2), 220L);
                break;
            case 1:
                hp0Var.h2.b(false);
                fo0.j(hp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 2:
                hp0Var.e2 = hp0Var.P1.indexOf(Integer.valueOf(((TLRPC.TL_premiumGiftCodeOption) obj).users));
                hp0Var.b1(true, true);
                hp0Var.a1(true);
                break;
            case 3:
                hp0Var.dismiss();
                bm.h3(new yo0(hp0Var, b2), 220L);
                break;
            case 4:
                hp0Var.h2.b(false);
                fo0.j(hp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
            case 5:
                ArrayList arrayList = hp0Var.W1;
                arrayList.clear();
                arrayList.addAll((List) obj);
                hp0Var.b1(true, true);
                break;
            default:
                hp0Var.h2.b(false);
                fo0.j(hp0Var.getContext(), (TLRPC.TL_error) obj);
                break;
        }
    }
}
