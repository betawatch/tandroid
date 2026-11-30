// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rna implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vna b;

    public /* synthetic */ rna(vna vnaVar, byte b) {
        this.a = b;
        this.b = vnaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vna vnaVar = this.b;
        switch (b) {
            case 0:
                if (!vnaVar.M && vnaVar.L) {
                    vnaVar.o(true);
                    break;
                } else {
                    d6 d6Var = vnaVar.f0;
                    if (d6Var != null) {
                        d6Var.b(-1);
                        break;
                    }
                }
                break;
            case 1:
                if (vnaVar.s.length() != 0) {
                    vnaVar.s.setText("");
                } else if (vnaVar.C()) {
                    vnaVar.n();
                }
                vnaVar.s.requestFocus();
                gl.F3(vnaVar.s);
                break;
            default:
                if (vnaVar.s.length() == 0) {
                    if (!vnaVar.C()) {
                        vnaVar.o(true);
                        break;
                    } else {
                        vnaVar.n();
                        break;
                    }
                } else {
                    vnaVar.s.setText("");
                    break;
                }
        }
    }
}
