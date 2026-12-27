// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j3b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3b b;

    public /* synthetic */ j3b(o3b o3bVar, byte b) {
        this.a = b;
        this.b = o3bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o3b o3bVar = this.b;
        switch (b) {
            case 0:
                if (!o3bVar.R && o3bVar.Q) {
                    o3bVar.y(true);
                    break;
                } else {
                    d6 d6Var = o3bVar.n0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (o3bVar.s.length() != 0) {
                    o3bVar.s.setText("");
                } else if (o3bVar.K()) {
                    while (o3bVar.K()) {
                        o3bVar.W();
                    }
                } else if (o3bVar.Q()) {
                    o3bVar.v();
                }
                o3bVar.s.requestFocus();
                an.J3(o3bVar.s);
                break;
            default:
                if (o3bVar.s.length() == 0) {
                    if (!o3bVar.Q()) {
                        o3bVar.y(true);
                        break;
                    } else {
                        o3bVar.v();
                        break;
                    }
                } else {
                    o3bVar.s.setText("");
                    break;
                }
        }
    }
}
