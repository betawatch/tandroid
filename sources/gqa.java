// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gqa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lqa b;

    public /* synthetic */ gqa(lqa lqaVar, byte b) {
        this.a = b;
        this.b = lqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lqa lqaVar = this.b;
        switch (b) {
            case 0:
                if (!lqaVar.O && lqaVar.N) {
                    lqaVar.x(true);
                    break;
                } else {
                    d6 d6Var = lqaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (lqaVar.s.length() != 0) {
                    lqaVar.s.setText("");
                } else if (lqaVar.L()) {
                    while (lqaVar.L()) {
                        lqaVar.W();
                    }
                } else if (lqaVar.Q()) {
                    lqaVar.t();
                }
                lqaVar.s.requestFocus();
                gl.F3(lqaVar.s);
                break;
            default:
                if (lqaVar.s.length() == 0) {
                    if (!lqaVar.Q()) {
                        lqaVar.x(true);
                        break;
                    } else {
                        lqaVar.t();
                        break;
                    }
                } else {
                    lqaVar.s.setText("");
                    break;
                }
        }
    }
}
