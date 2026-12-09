// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pa5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za5 b;

    public /* synthetic */ pa5(za5 za5Var, byte b) {
        this.a = b;
        this.b = za5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        za5 za5Var = this.b;
        switch (b) {
            case 0:
                if (!za5Var.a() && !za5Var.d) {
                    za5Var.d = false;
                    if (!za5Var.f) {
                        za5Var.f = true;
                        za5Var.b.c();
                    }
                    if (!za5Var.e) {
                        za5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!za5Var.a() && !za5Var.d) {
                    za5Var.d = false;
                    if (!za5Var.f) {
                        za5Var.f = true;
                        za5Var.b.c();
                    }
                    if (!za5Var.e) {
                        za5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
