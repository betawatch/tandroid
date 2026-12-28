// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b27 b;

    public /* synthetic */ r17(b27 b27Var, byte b) {
        this.a = b;
        this.b = b27Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b27 b27Var = this.b;
        switch (b) {
            case 0:
                b27Var.dismiss();
                break;
            default:
                if (b27Var.r.g()) {
                    b27Var.f.getClass();
                    q27.j(2);
                }
                b27Var.dismiss();
                break;
        }
    }
}
