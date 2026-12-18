// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy0 b;

    public /* synthetic */ n00(wy0 wy0Var, byte b) {
        this.a = b;
        this.b = wy0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        wy0 wy0Var = this.b;
        switch (b) {
            case 0:
                wy0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.v7;
                wy0Var.run();
                break;
        }
    }
}
