// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc1 b;

    public /* synthetic */ pb1(mc1 mc1Var, byte b) {
        this.a = b;
        this.b = mc1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                mc1 mc1Var = this.b;
                fh2 h1 = mc1Var.getMessagesController().h1(l.longValue(), false, null);
                TLRPC.Chat N0 = mc1Var.getMessagesController().N0(l);
                mc1Var.P = N0;
                if (h1 == null) {
                    mc1Var.Q = l;
                    mc1Var.getMessagesController().i3(0, l.longValue(), true);
                    break;
                } else {
                    d8d.l(N0, null, false, null, mc1Var.getParentActivity(), mc1Var, mc1Var.getAccountInstance());
                    break;
                }
            default:
                mc1.r0(this.b);
                break;
        }
    }
}
