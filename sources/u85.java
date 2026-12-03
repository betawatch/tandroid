// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u85 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e95 b;

    public /* synthetic */ u85(e95 e95Var, byte b) {
        this.a = b;
        this.b = e95Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        e95 e95Var = this.b;
        switch (b) {
            case 0:
                if (!e95Var.a() && !e95Var.d) {
                    e95Var.d = false;
                    if (!e95Var.f) {
                        e95Var.f = true;
                        e95Var.b.c();
                    }
                    if (!e95Var.e) {
                        e95Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!e95Var.a() && !e95Var.d) {
                    e95Var.d = false;
                    if (!e95Var.f) {
                        e95Var.f = true;
                        e95Var.b.c();
                    }
                    if (!e95Var.e) {
                        e95Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
