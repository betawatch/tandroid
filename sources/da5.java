// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class da5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na5 b;

    public /* synthetic */ da5(na5 na5Var, byte b) {
        this.a = b;
        this.b = na5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        na5 na5Var = this.b;
        switch (b) {
            case 0:
                if (!na5Var.a() && !na5Var.d) {
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.c();
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!na5Var.a() && !na5Var.d) {
                    na5Var.d = false;
                    if (!na5Var.f) {
                        na5Var.f = true;
                        na5Var.b.c();
                    }
                    if (!na5Var.e) {
                        na5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
