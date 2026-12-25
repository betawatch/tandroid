// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni6 b;

    public /* synthetic */ fi6(ni6 ni6Var, byte b) {
        this.a = b;
        this.b = ni6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ni6 ni6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = ni6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                ni6Var.r.a();
                break;
            case 1:
                ni6Var.g();
                break;
            case 2:
                o8 o8Var2 = ni6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ni6Var.d();
                break;
            default:
                ni6Var.r.e();
                break;
        }
    }
}
