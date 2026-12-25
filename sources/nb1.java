// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc1 b;

    public /* synthetic */ nb1(kc1 kc1Var, byte b) {
        this.a = b;
        this.b = kc1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                kc1 kc1Var = this.b;
                dh2 i1 = kc1Var.getMessagesController().i1(l.longValue(), false, null);
                TLRPC.Chat O0 = kc1Var.getMessagesController().O0(l);
                kc1Var.P = O0;
                if (i1 == null) {
                    kc1Var.Q = l;
                    kc1Var.getMessagesController().j3(0, l.longValue(), true);
                    break;
                } else {
                    t6d.l(O0, null, false, null, kc1Var.getParentActivity(), kc1Var, kc1Var.getAccountInstance());
                    break;
                }
            default:
                kc1.r0(this.b);
                break;
        }
    }
}
