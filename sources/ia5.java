// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ia5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr7 b;

    public /* synthetic */ ia5(xr7 xr7Var, byte b) {
        this.a = b;
        this.b = xr7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        xr7 xr7Var = this.b;
        switch (b) {
            case 0:
                xr7Var.dismiss();
                break;
            default:
                xr7Var.dismiss();
                break;
        }
    }
}
