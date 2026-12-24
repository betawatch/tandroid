// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey0 b;

    public /* synthetic */ i00(ey0 ey0Var, byte b) {
        this.a = b;
        this.b = ey0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ey0 ey0Var = this.b;
        switch (b) {
            case 0:
                ey0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.g7;
                ey0Var.run();
                break;
        }
    }
}
