// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc1 b;

    public /* synthetic */ jb1(gc1 gc1Var, byte b) {
        this.a = b;
        this.b = gc1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                gc1 gc1Var = this.b;
                wg2 i1 = gc1Var.getMessagesController().i1(l.longValue(), false, null);
                TLRPC.Chat O0 = gc1Var.getMessagesController().O0(l);
                gc1Var.P = O0;
                if (i1 == null) {
                    gc1Var.Q = l;
                    gc1Var.getMessagesController().j3(0, l.longValue(), true);
                    break;
                } else {
                    lre.l(O0, null, false, null, gc1Var.getParentActivity(), gc1Var, gc1Var.getAccountInstance());
                    break;
                }
            default:
                gc1.s0(this.b);
                break;
        }
    }
}
