// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class iz6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz6 b;

    public /* synthetic */ iz6(sz6 sz6Var, byte b) {
        this.a = b;
        this.b = sz6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        sz6 sz6Var = this.b;
        switch (b) {
            case 0:
                sz6Var.dismiss();
                break;
            default:
                if (sz6Var.r.g()) {
                    sz6Var.f.getClass();
                    h07.j(2);
                }
                sz6Var.dismiss();
                break;
        }
    }
}
