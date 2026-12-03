// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    brc.l(M0, null, false, null, ia1Var.getParentActivity(), ia1Var, ia1Var.getAccountInstance());
                    break;
                }
            default:
                ia1.k0(this.b);
                break;
        }
    }
}
