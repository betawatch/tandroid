// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ka1 b;

    public /* synthetic */ n91(ka1 ka1Var, byte b) {
        this.a = b;
        this.b = ka1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ka1 ka1Var = this.b;
                be2 h1 = ka1Var.getMessagesController().h1(l.longValue(), false, null);
                TLRPC.Chat N0 = ka1Var.getMessagesController().N0(l);
                ka1Var.M = N0;
                if (h1 == null) {
                    ka1Var.N = l;
                    ka1Var.getMessagesController().f3(0, l.longValue(), true);
                    break;
                } else {
                    aoc.l(N0, null, false, null, ka1Var.getParentActivity(), ka1Var, ka1Var.getAccountInstance());
                    break;
                }
            default:
                ka1.k0(this.b);
                break;
        }
    }
}
