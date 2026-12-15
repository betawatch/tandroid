// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ub6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc6 b;

    public /* synthetic */ ub6(cc6 cc6Var, byte b) {
        this.a = b;
        this.b = cc6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cc6 cc6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = cc6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                cc6Var.r.a();
                break;
            case 1:
                cc6Var.g();
                break;
            case 2:
                o8 o8Var2 = cc6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                cc6Var.d();
                break;
            default:
                cc6Var.r.g();
                break;
        }
    }
}
