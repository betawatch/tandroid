// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qy6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az6 b;

    public /* synthetic */ qy6(az6 az6Var, byte b) {
        this.a = b;
        this.b = az6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        az6 az6Var = this.b;
        switch (b) {
            case 0:
                az6Var.dismiss();
                break;
            default:
                if (az6Var.r.g()) {
                    az6Var.f.getClass();
                    pz6.j(2);
                }
                az6Var.dismiss();
                break;
        }
    }
}
