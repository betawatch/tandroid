// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ ea1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                za1 za1Var = this.b;
                ne2 i1 = za1Var.getMessagesController().i1(l.longValue(), false, null);
                tub O0 = za1Var.getMessagesController().O0(l);
                za1Var.P = O0;
                if (i1 == null) {
                    za1Var.Q = l;
                    za1Var.getMessagesController().j3(0, l.longValue(), true);
                    break;
                } else {
                    yhf.l(O0, null, false, null, za1Var.getParentActivity(), za1Var, za1Var.getAccountInstance());
                    break;
                }
            default:
                za1.s0(this.b);
                break;
        }
    }
}
