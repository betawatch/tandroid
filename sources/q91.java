// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa1 b;

    public /* synthetic */ q91(oa1 oa1Var, byte b) {
        this.a = b;
        this.b = oa1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                oa1 oa1Var = this.b;
                qe2 g1 = oa1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = oa1Var.getMessagesController().M0(l);
                oa1Var.M = M0;
                if (g1 == null) {
                    oa1Var.N = l;
                    oa1Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    xsc.l(M0, null, false, null, oa1Var.getParentActivity(), oa1Var, oa1Var.getAccountInstance());
                    break;
                }
            default:
                oa1.k0(this.b);
                break;
        }
    }
}
