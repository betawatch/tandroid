// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la1 b;

    public /* synthetic */ r91(la1 la1Var, byte b) {
        this.a = b;
        this.b = la1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                la1 la1Var = this.b;
                ed2 i1 = la1Var.getMessagesController().i1(l.longValue(), false, null);
                iqb O0 = la1Var.getMessagesController().O0(l);
                la1Var.P = O0;
                if (i1 == null) {
                    la1Var.Q = l;
                    la1Var.getMessagesController().h3(0, l.longValue(), true);
                    break;
                } else {
                    pei.l(O0, null, false, null, la1Var.getParentActivity(), la1Var, la1Var.getAccountInstance());
                    break;
                }
            default:
                la1.r0(this.b);
                break;
        }
    }
}
