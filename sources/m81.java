// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k91 b;

    public /* synthetic */ m81(k91 k91Var, byte b) {
        this.a = b;
        this.b = k91Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                k91 k91Var = this.b;
                dd2 g1 = k91Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = k91Var.getMessagesController().M0(l);
                k91Var.M = M0;
                if (g1 == null) {
                    k91Var.N = l;
                    k91Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    pnc.l(M0, null, false, null, k91Var.getParentActivity(), k91Var, k91Var.getAccountInstance());
                    break;
                }
            default:
                k91.i0(this.b);
                break;
        }
    }
}
