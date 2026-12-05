// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class isa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nsa b;

    public /* synthetic */ isa(nsa nsaVar, byte b) {
        this.a = b;
        this.b = nsaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                if (!nsaVar.O && nsaVar.N) {
                    nsaVar.w(true);
                    break;
                } else {
                    d6 d6Var = nsaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (nsaVar.s.length() != 0) {
                    nsaVar.s.setText("");
                } else if (nsaVar.K()) {
                    while (nsaVar.K()) {
                        nsaVar.V();
                    }
                } else if (nsaVar.P()) {
                    nsaVar.t();
                }
                nsaVar.s.requestFocus();
                pl.G3(nsaVar.s);
                break;
            default:
                if (nsaVar.s.length() == 0) {
                    if (!nsaVar.P()) {
                        nsaVar.w(true);
                        break;
                    } else {
                        nsaVar.t();
                        break;
                    }
                } else {
                    nsaVar.s.setText("");
                    break;
                }
        }
    }
}
