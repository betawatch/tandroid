// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a27 b;

    public /* synthetic */ q17(a27 a27Var, byte b) {
        this.a = b;
        this.b = a27Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        a27 a27Var = this.b;
        switch (b) {
            case 0:
                a27Var.dismiss();
                break;
            default:
                if (a27Var.r.g()) {
                    a27Var.f.getClass();
                    o27.j(2);
                }
                a27Var.dismiss();
                break;
        }
    }
}
