// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fg5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az7 b;

    public /* synthetic */ fg5(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.dismiss();
                break;
            default:
                az7Var.dismiss();
                break;
        }
    }
}
