// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;

    public /* synthetic */ ms7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.g1();
                break;
            default:
                pt7Var.finishPreviewFragment();
                break;
        }
    }
}
