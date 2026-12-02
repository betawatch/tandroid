// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx0 b;

    public /* synthetic */ iz(lx0 lx0Var, byte b) {
        this.a = b;
        this.b = lx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lx0 lx0Var = this.b;
        switch (b) {
            case 0:
                lx0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.Z6;
                lx0Var.run();
                break;
        }
    }
}
