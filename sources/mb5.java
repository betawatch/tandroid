// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mb5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb5 b;

    public /* synthetic */ mb5(wb5 wb5Var, byte b) {
        this.a = b;
        this.b = wb5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wb5 wb5Var = this.b;
        switch (b) {
            case 0:
                if (!wb5Var.a() && !wb5Var.d) {
                    wb5Var.d = false;
                    if (!wb5Var.f) {
                        wb5Var.f = true;
                        wb5Var.b.c();
                    }
                    if (!wb5Var.e) {
                        wb5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!wb5Var.a() && !wb5Var.d) {
                    wb5Var.d = false;
                    if (!wb5Var.f) {
                        wb5Var.f = true;
                        wb5Var.b.c();
                    }
                    if (!wb5Var.e) {
                        wb5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
