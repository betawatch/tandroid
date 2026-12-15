// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                    p27.j(2);
                }
                b27Var.dismiss();
                break;
        }
    }
}
