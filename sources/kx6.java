// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kx6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux6 b;

    public /* synthetic */ kx6(ux6 ux6Var, byte b) {
        this.a = b;
        this.b = ux6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ux6 ux6Var = this.b;
        switch (b) {
            case 0:
                ux6Var.dismiss();
                break;
            default:
                if (ux6Var.r.g()) {
                    ux6Var.f.getClass();
                    iy6.j(2);
                }
                ux6Var.dismiss();
                break;
        }
    }
}
