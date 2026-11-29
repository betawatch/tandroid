// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aoa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eoa b;

    public /* synthetic */ aoa(eoa eoaVar, byte b) {
        this.a = b;
        this.b = eoaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        eoa eoaVar = this.b;
        switch (b) {
            case 0:
                if (!eoaVar.M && eoaVar.L) {
                    eoaVar.p(true);
                    break;
                } else {
                    d6 d6Var = eoaVar.f0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (eoaVar.s.length() != 0) {
                    eoaVar.s.setText("");
                } else if (eoaVar.D()) {
                    eoaVar.o();
                }
                eoaVar.s.requestFocus();
                hm.E3(eoaVar.s);
                break;
            default:
                if (eoaVar.s.length() == 0) {
                    if (!eoaVar.D()) {
                        eoaVar.p(true);
                        break;
                    } else {
                        eoaVar.o();
                        break;
                    }
                } else {
                    eoaVar.s.setText("");
                    break;
                }
        }
    }
}
