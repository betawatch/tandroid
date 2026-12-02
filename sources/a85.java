// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
