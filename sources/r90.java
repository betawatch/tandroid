// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r90 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz8 b;

    public /* synthetic */ r90(iz8 iz8Var, byte b) {
        this.a = b;
        this.b = iz8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        iz8 iz8Var = this.b;
        switch (b) {
            case 0:
                iz8Var.b(true);
                break;
            case 1:
                iz8Var.b(true);
                break;
            case 2:
                iz8Var.b(true);
                break;
            default:
                iz8Var.b(true);
                break;
        }
    }
}
