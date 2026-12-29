// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bva implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gva b;

    public /* synthetic */ bva(gva gvaVar, byte b) {
        this.a = b;
        this.b = gvaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        gva gvaVar = this.b;
        switch (b) {
            case 0:
                if (!gvaVar.R && gvaVar.Q) {
                    gvaVar.y(true);
                    break;
                } else {
                    c6 c6Var = gvaVar.n0;
                    if (c6Var != null) {
                        c6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (gvaVar.s.length() != 0) {
                    gvaVar.s.setText("");
                } else if (gvaVar.L()) {
                    while (gvaVar.L()) {
                        gvaVar.X();
                    }
                } else if (gvaVar.Q()) {
                    gvaVar.v();
                }
                gvaVar.s.requestFocus();
                nm.J3(gvaVar.s);
                break;
            default:
                if (gvaVar.s.length() == 0) {
                    if (!gvaVar.Q()) {
                        gvaVar.y(true);
                        break;
                    } else {
                        gvaVar.v();
                        break;
                    }
                } else {
                    gvaVar.s.setText("");
                    break;
                }
        }
    }
}
