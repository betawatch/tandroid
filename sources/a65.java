// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k65 b;

    public /* synthetic */ a65(k65 k65Var, byte b) {
        this.a = b;
        this.b = k65Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k65 k65Var = this.b;
        switch (b) {
            case 0:
                if (!k65Var.a() && !k65Var.d) {
                    k65Var.d = false;
                    if (!k65Var.f) {
                        k65Var.f = true;
                        k65Var.b.c();
                    }
                    if (!k65Var.e) {
                        k65Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!k65Var.a() && !k65Var.d) {
                    k65Var.d = false;
                    if (!k65Var.f) {
                        k65Var.f = true;
                        k65Var.b.c();
                    }
                    if (!k65Var.e) {
                        k65Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
