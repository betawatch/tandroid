// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x17 b;

    public /* synthetic */ n17(x17 x17Var, byte b) {
        this.a = b;
        this.b = x17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        x17 x17Var = this.b;
        switch (b) {
            case 0:
                x17Var.dismiss();
                break;
            default:
                if (x17Var.r.g()) {
                    x17Var.f.getClass();
                    l27.j(2);
                }
                x17Var.dismiss();
                break;
        }
    }
}
