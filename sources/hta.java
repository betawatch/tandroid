// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hta implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mta b;

    public /* synthetic */ hta(mta mtaVar, byte b) {
        this.a = b;
        this.b = mtaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        mta mtaVar = this.b;
        switch (b) {
            case 0:
                if (!mtaVar.R && mtaVar.Q) {
                    mtaVar.y(true);
                    break;
                } else {
                    c6 c6Var = mtaVar.n0;
                    if (c6Var != null) {
                        c6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (mtaVar.s.length() != 0) {
                    mtaVar.s.setText("");
                } else if (mtaVar.L()) {
                    while (mtaVar.L()) {
                        mtaVar.W();
                    }
                } else if (mtaVar.Q()) {
                    mtaVar.v();
                }
                mtaVar.s.requestFocus();
                nm.J3(mtaVar.s);
                break;
            default:
                if (mtaVar.s.length() == 0) {
                    if (!mtaVar.Q()) {
                        mtaVar.y(true);
                        break;
                    } else {
                        mtaVar.v();
                        break;
                    }
                } else {
                    mtaVar.s.setText("");
                    break;
                }
        }
    }
}
