// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class koa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ poa b;

    public /* synthetic */ koa(poa poaVar, byte b) {
        this.a = b;
        this.b = poaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        poa poaVar = this.b;
        switch (b) {
            case 0:
                if (!poaVar.R && poaVar.Q) {
                    poaVar.y(true);
                    break;
                } else {
                    e6 e6Var = poaVar.n0;
                    if (e6Var != null) {
                        e6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (poaVar.s.length() != 0) {
                    poaVar.s.setText("");
                } else if (poaVar.K()) {
                    while (poaVar.K()) {
                        poaVar.W();
                    }
                } else if (poaVar.P()) {
                    poaVar.v();
                }
                poaVar.s.requestFocus();
                pm.J3(poaVar.s);
                break;
            default:
                if (poaVar.s.length() == 0) {
                    if (!poaVar.P()) {
                        poaVar.y(true);
                        break;
                    } else {
                        poaVar.v();
                        break;
                    }
                } else {
                    poaVar.s.setText("");
                    break;
                }
        }
    }
}
