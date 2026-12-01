// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
