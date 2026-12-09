// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xta b;

    public /* synthetic */ sta(xta xtaVar, byte b) {
        this.a = b;
        this.b = xtaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xta xtaVar = this.b;
        switch (b) {
            case 0:
                if (!xtaVar.O && xtaVar.N) {
                    xtaVar.x(true);
                    break;
                } else {
                    d6 d6Var = xtaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (xtaVar.s.length() != 0) {
                    xtaVar.s.setText("");
                } else if (xtaVar.K()) {
                    while (xtaVar.K()) {
                        xtaVar.W();
                    }
                } else if (xtaVar.P()) {
                    xtaVar.u();
                }
                xtaVar.s.requestFocus();
                bm.H3(xtaVar.s);
                break;
            default:
                if (xtaVar.s.length() == 0) {
                    if (!xtaVar.P()) {
                        xtaVar.x(true);
                        break;
                    } else {
                        xtaVar.u();
                        break;
                    }
                } else {
                    xtaVar.s.setText("");
                    break;
                }
        }
    }
}
