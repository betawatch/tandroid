// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class py6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy6 b;

    public /* synthetic */ py6(zy6 zy6Var, byte b) {
        this.a = b;
        this.b = zy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zy6 zy6Var = this.b;
        switch (b) {
            case 0:
                zy6Var.dismiss();
                break;
            default:
                if (zy6Var.r.g()) {
                    zy6Var.f.getClass();
                    oz6.j(2);
                }
                zy6Var.dismiss();
                break;
        }
    }
}
