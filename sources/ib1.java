// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ib1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc1 b;

    public /* synthetic */ ib1(fc1 fc1Var, byte b) {
        this.a = b;
        this.b = fc1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                fc1 fc1Var = this.b;
                vg2 i1 = fc1Var.getMessagesController().i1(l.longValue(), false, null);
                TLRPC.Chat O0 = fc1Var.getMessagesController().O0(l);
                fc1Var.P = O0;
                if (i1 == null) {
                    fc1Var.Q = l;
                    fc1Var.getMessagesController().j3(0, l.longValue(), true);
                    break;
                } else {
                    wpe.l(O0, null, false, null, fc1Var.getParentActivity(), fc1Var, fc1Var.getAccountInstance());
                    break;
                }
            default:
                fc1.s0(this.b);
                break;
        }
    }
}
