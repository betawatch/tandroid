// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy0 b;

    public /* synthetic */ h00(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                iy0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.s7;
                iy0Var.run();
                break;
        }
    }
}
