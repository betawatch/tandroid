// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fqa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kqa b;

    public /* synthetic */ fqa(kqa kqaVar, byte b) {
        this.a = b;
        this.b = kqaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        kqa kqaVar = this.b;
        switch (b) {
            case 0:
                if (!kqaVar.O && kqaVar.N) {
                    kqaVar.x(true);
                    break;
                } else {
                    d6 d6Var = kqaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (kqaVar.s.length() != 0) {
                    kqaVar.s.setText("");
                } else if (kqaVar.L()) {
                    while (kqaVar.L()) {
                        kqaVar.W();
                    }
                } else if (kqaVar.Q()) {
                    kqaVar.t();
                }
                kqaVar.s.requestFocus();
                gl.F3(kqaVar.s);
                break;
            default:
                if (kqaVar.s.length() == 0) {
                    if (!kqaVar.Q()) {
                        kqaVar.x(true);
                        break;
                    } else {
                        kqaVar.t();
                        break;
                    }
                } else {
                    kqaVar.s.setText("");
                    break;
                }
        }
    }
}
