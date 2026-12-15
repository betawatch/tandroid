// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tua implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yua b;

    public /* synthetic */ tua(yua yuaVar, byte b) {
        this.a = b;
        this.b = yuaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yua yuaVar = this.b;
        switch (b) {
            case 0:
                if (!yuaVar.O && yuaVar.N) {
                    yuaVar.x(true);
                    break;
                } else {
                    d6 d6Var = yuaVar.k0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (yuaVar.s.length() != 0) {
                    yuaVar.s.setText("");
                } else if (yuaVar.K()) {
                    while (yuaVar.K()) {
                        yuaVar.V();
                    }
                } else if (yuaVar.P()) {
                    yuaVar.t();
                }
                yuaVar.s.requestFocus();
                bm.H3(yuaVar.s);
                break;
            default:
                if (yuaVar.s.length() == 0) {
                    if (!yuaVar.P()) {
                        yuaVar.x(true);
                        break;
                    } else {
                        yuaVar.t();
                        break;
                    }
                } else {
                    yuaVar.s.setText("");
                    break;
                }
        }
    }
}
