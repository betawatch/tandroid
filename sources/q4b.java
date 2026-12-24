// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;

    public /* synthetic */ q4b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (!v4bVar.R && v4bVar.Q) {
                    v4bVar.y(true);
                    break;
                } else {
                    d6 d6Var = v4bVar.n0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (v4bVar.s.length() != 0) {
                    v4bVar.s.setText("");
                } else if (v4bVar.K()) {
                    while (v4bVar.K()) {
                        v4bVar.V();
                    }
                } else if (v4bVar.P()) {
                    v4bVar.u();
                }
                v4bVar.s.requestFocus();
                cn.I3(v4bVar.s);
                break;
            default:
                if (v4bVar.s.length() == 0) {
                    if (!v4bVar.P()) {
                        v4bVar.y(true);
                        break;
                    } else {
                        v4bVar.u();
                        break;
                    }
                } else {
                    v4bVar.s.setText("");
                    break;
                }
        }
    }
}
