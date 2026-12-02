// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k85 b;

    public /* synthetic */ a85(k85 k85Var, byte b) {
        this.a = b;
        this.b = k85Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k85 k85Var = this.b;
        switch (b) {
            case 0:
                if (!k85Var.a() && !k85Var.d) {
                    k85Var.d = false;
                    if (!k85Var.f) {
                        k85Var.f = true;
                        k85Var.b.c();
                    }
                    if (!k85Var.e) {
                        k85Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!k85Var.a() && !k85Var.d) {
                    k85Var.d = false;
                    if (!k85Var.f) {
                        k85Var.f = true;
                        k85Var.b.c();
                    }
                    if (!k85Var.e) {
                        k85Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
