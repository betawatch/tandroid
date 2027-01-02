// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fa1 b;

    public /* synthetic */ l91(fa1 fa1Var, byte b) {
        this.a = b;
        this.b = fa1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                Long l = (Long) view.getTag();
                fa1 fa1Var = this.b;
                jc2 i1 = fa1Var.getMessagesController().i1(l.longValue(), false, null);
                jlb O0 = fa1Var.getMessagesController().O0(l);
                fa1Var.P = O0;
                if (i1 == null) {
                    fa1Var.Q = l;
                    fa1Var.getMessagesController().h3(0, l.longValue(), true);
                    break;
                } else {
                    efi.l(O0, null, false, null, fa1Var.getParentActivity(), fa1Var, fa1Var.getAccountInstance());
                    break;
                }
            default:
                fa1.s0(this.b);
                break;
        }
    }
}
