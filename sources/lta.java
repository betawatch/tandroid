// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qta b;

    public /* synthetic */ lta(qta qtaVar, byte b) {
        this.a = b;
        this.b = qtaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qta qtaVar = this.b;
        switch (b) {
            case 0:
                if (!qtaVar.O && qtaVar.N) {
                    qtaVar.x(true);
                    break;
                } else {
                    d6 d6Var = qtaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (qtaVar.s.length() != 0) {
                    qtaVar.s.setText("");
                } else if (qtaVar.K()) {
                    while (qtaVar.K()) {
                        qtaVar.W();
                    }
                } else if (qtaVar.P()) {
                    qtaVar.u();
                }
                qtaVar.s.requestFocus();
                am.H3(qtaVar.s);
                break;
            default:
                if (qtaVar.s.length() == 0) {
                    if (!qtaVar.P()) {
                        qtaVar.x(true);
                        break;
                    } else {
                        qtaVar.u();
                        break;
                    }
                } else {
                    qtaVar.s.setText("");
                    break;
                }
        }
    }
}
