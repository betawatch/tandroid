// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb1 b;

    public /* synthetic */ qa1(nb1 nb1Var, byte b) {
        this.a = b;
        this.b = nb1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                nb1 nb1Var = this.b;
                bg2 g1 = nb1Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = nb1Var.getMessagesController().M0(l);
                nb1Var.P = M0;
                if (g1 == null) {
                    nb1Var.Q = l;
                    nb1Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    u5d.l(M0, null, false, null, nb1Var.getParentActivity(), nb1Var, nb1Var.getAccountInstance());
                    break;
                }
            default:
                nb1.r0(this.b);
                break;
        }
    }
}
