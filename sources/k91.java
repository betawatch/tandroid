// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ia1 b;

    public /* synthetic */ k91(ia1 ia1Var, byte b) {
        this.a = b;
        this.b = ia1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ia1 ia1Var = this.b;
                le2 g1 = ia1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = ia1Var.getMessagesController().M0(l);
                ia1Var.M = M0;
                if (g1 == null) {
                    ia1Var.N = l;
                    ia1Var.getMessagesController().d3(0, l.longValue(), true);
                    break;
                } else {
                    arc.l(M0, null, false, null, ia1Var.getParentActivity(), ia1Var, ia1Var.getAccountInstance());
                    break;
                }
            default:
                ia1.k0(this.b);
                break;
        }
    }
}
