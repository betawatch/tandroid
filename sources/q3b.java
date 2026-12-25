// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3b b;

    public /* synthetic */ q3b(v3b v3bVar, byte b) {
        this.a = b;
        this.b = v3bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v3b v3bVar = this.b;
        switch (b) {
            case 0:
                if (!v3bVar.R && v3bVar.Q) {
                    v3bVar.z(true);
                    break;
                } else {
                    d6 d6Var = v3bVar.n0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (v3bVar.s.length() != 0) {
                    v3bVar.s.setText("");
                } else if (v3bVar.L()) {
                    while (v3bVar.L()) {
                        v3bVar.W();
                    }
                } else if (v3bVar.Q()) {
                    v3bVar.v();
                }
                v3bVar.s.requestFocus();
                cn.I3(v3bVar.s);
                break;
            default:
                if (v3bVar.s.length() == 0) {
                    if (!v3bVar.Q()) {
                        v3bVar.z(true);
                        break;
                    } else {
                        v3bVar.v();
                        break;
                    }
                } else {
                    v3bVar.s.setText("");
                    break;
                }
        }
    }
}
