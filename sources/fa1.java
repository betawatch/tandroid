// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab1 b;

    public /* synthetic */ fa1(ab1 ab1Var, byte b) {
        this.a = b;
        this.b = ab1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                ab1 ab1Var = this.b;
                oe2 i1 = ab1Var.getMessagesController().i1(l.longValue(), false, null);
                bxb O0 = ab1Var.getMessagesController().O0(l);
                ab1Var.P = O0;
                if (i1 == null) {
                    ab1Var.Q = l;
                    ab1Var.getMessagesController().h3(0, l.longValue(), true);
                    break;
                } else {
                    ulf.l(O0, null, false, null, ab1Var.getParentActivity(), ab1Var, ab1Var.getAccountInstance());
                    break;
                }
            default:
                ab1.s0(this.b);
                break;
        }
    }
}
