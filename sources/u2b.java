// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u2b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z2b b;

    public /* synthetic */ u2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                if (!z2bVar.R && z2bVar.Q) {
                    z2bVar.w(true);
                    break;
                } else {
                    d6 d6Var = z2bVar.n0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (z2bVar.s.length() != 0) {
                    z2bVar.s.setText("");
                } else if (z2bVar.I()) {
                    while (z2bVar.I()) {
                        z2bVar.U();
                    }
                } else if (z2bVar.O()) {
                    z2bVar.t();
                }
                z2bVar.s.requestFocus();
                cm.H3(z2bVar.s);
                break;
            default:
                if (z2bVar.s.length() == 0) {
                    if (!z2bVar.O()) {
                        z2bVar.w(true);
                        break;
                    } else {
                        z2bVar.t();
                        break;
                    }
                } else {
                    z2bVar.s.setText("");
                    break;
                }
        }
    }
}
