// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class t17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d27 b;

    public /* synthetic */ t17(d27 d27Var, byte b) {
        this.a = b;
        this.b = d27Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d27 d27Var = this.b;
        switch (b) {
            case 0:
                d27Var.dismiss();
                break;
            default:
                if (d27Var.r.g()) {
                    d27Var.f.getClass();
                    r27.j(2);
                }
                d27Var.dismiss();
                break;
        }
    }
}
