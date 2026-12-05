// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o95 b;

    public /* synthetic */ e95(o95 o95Var, byte b) {
        this.a = b;
        this.b = o95Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        o95 o95Var = this.b;
        switch (b) {
            case 0:
                if (!o95Var.a() && !o95Var.d) {
                    o95Var.d = false;
                    if (!o95Var.f) {
                        o95Var.f = true;
                        o95Var.b.c();
                    }
                    if (!o95Var.e) {
                        o95Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!o95Var.a() && !o95Var.d) {
                    o95Var.d = false;
                    if (!o95Var.f) {
                        o95Var.f = true;
                        o95Var.b.c();
                    }
                    if (!o95Var.e) {
                        o95Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
