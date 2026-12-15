// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ga5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur7 b;

    public /* synthetic */ ga5(ur7 ur7Var, byte b) {
        this.a = b;
        this.b = ur7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ur7 ur7Var = this.b;
        switch (b) {
            case 0:
                ur7Var.dismiss();
                break;
            default:
                ur7Var.dismiss();
                break;
        }
    }
}
