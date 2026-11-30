// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax6 b;

    public /* synthetic */ qw6(ax6 ax6Var, byte b) {
        this.a = b;
        this.b = ax6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ax6 ax6Var = this.b;
        switch (b) {
            case 0:
                ax6Var.dismiss();
                break;
            default:
                if (ax6Var.r.g()) {
                    ax6Var.f.getClass();
                    px6.j(2);
                }
                ax6Var.dismiss();
                break;
        }
    }
}
