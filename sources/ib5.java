// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ib5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb5 b;

    public /* synthetic */ ib5(sb5 sb5Var, byte b) {
        this.a = b;
        this.b = sb5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sb5 sb5Var = this.b;
        switch (b) {
            case 0:
                if (!sb5Var.a() && !sb5Var.d) {
                    sb5Var.d = false;
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        sb5Var.b.c();
                    }
                    if (!sb5Var.e) {
                        sb5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!sb5Var.a() && !sb5Var.d) {
                    sb5Var.d = false;
                    if (!sb5Var.f) {
                        sb5Var.f = true;
                        sb5Var.b.c();
                    }
                    if (!sb5Var.e) {
                        sb5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
