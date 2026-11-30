// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                ed2 g1 = k91Var.getMessagesController().g1(l.longValue(), false, null);
                TLRPC.Chat M0 = k91Var.getMessagesController().M0(l);
                k91Var.M = M0;
                if (g1 == null) {
                    k91Var.N = l;
                    k91Var.getMessagesController().e3(0, l.longValue(), true);
                    break;
                } else {
                    yoc.l(M0, null, false, null, k91Var.getParentActivity(), k91Var, k91Var.getAccountInstance());
                    break;
                }
            default:
                k91.j0(this.b);
                break;
        }
    }
}
