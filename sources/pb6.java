// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb6 b;

    public /* synthetic */ pb6(xb6 xb6Var, byte b) {
        this.a = b;
        this.b = xb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = xb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                xb6Var.r.a();
                break;
            case 1:
                xb6Var.g();
                break;
            case 2:
                o8 o8Var2 = xb6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                xb6Var.d();
                break;
            default:
                xb6Var.r.g();
                break;
        }
    }
}
