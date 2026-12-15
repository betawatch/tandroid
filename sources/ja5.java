// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ja5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yr7 b;

    public /* synthetic */ ja5(yr7 yr7Var, byte b) {
        this.a = b;
        this.b = yr7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yr7 yr7Var = this.b;
        switch (b) {
            case 0:
                yr7Var.dismiss();
                break;
            default:
                yr7Var.dismiss();
                break;
        }
    }
}
