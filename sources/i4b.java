// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i4b implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4b b;

    public /* synthetic */ i4b(n4b n4bVar, byte b) {
        this.a = b;
        this.b = n4bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        n4b n4bVar = this.b;
        switch (b) {
            case 0:
                if (!n4bVar.R && n4bVar.Q) {
                    n4bVar.y(true);
                    break;
                } else {
                    d6 d6Var = n4bVar.n0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (n4bVar.s.length() != 0) {
                    n4bVar.s.setText("");
                } else if (n4bVar.K()) {
                    while (n4bVar.K()) {
                        n4bVar.W();
                    }
                } else if (n4bVar.Q()) {
                    n4bVar.v();
                }
                n4bVar.s.requestFocus();
                an.J3(n4bVar.s);
                break;
            default:
                if (n4bVar.s.length() == 0) {
                    if (!n4bVar.Q()) {
                        n4bVar.y(true);
                        break;
                    } else {
                        n4bVar.v();
                        break;
                    }
                } else {
                    n4bVar.s.setText("");
                    break;
                }
        }
    }
}
