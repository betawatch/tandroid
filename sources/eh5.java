// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class eh5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oh5 b;

    public /* synthetic */ eh5(oh5 oh5Var, byte b) {
        this.a = b;
        this.b = oh5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        oh5 oh5Var = this.b;
        switch (b) {
            case 0:
                if (!oh5Var.a() && !oh5Var.d) {
                    oh5Var.d = false;
                    if (!oh5Var.f) {
                        oh5Var.f = true;
                        oh5Var.b.c();
                    }
                    if (!oh5Var.e) {
                        oh5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!oh5Var.a() && !oh5Var.d) {
                    oh5Var.d = false;
                    if (!oh5Var.f) {
                        oh5Var.f = true;
                        oh5Var.b.c();
                    }
                    if (!oh5Var.e) {
                        oh5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
