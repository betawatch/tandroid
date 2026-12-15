// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb6 b;

    public /* synthetic */ rb6(zb6 zb6Var, byte b) {
        this.a = b;
        this.b = zb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zb6 zb6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = zb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                zb6Var.r.a();
                break;
            case 1:
                zb6Var.g();
                break;
            case 2:
                o8 o8Var2 = zb6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                zb6Var.d();
                break;
            default:
                zb6Var.r.g();
                break;
        }
    }
}
