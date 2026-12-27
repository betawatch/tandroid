// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz0 b;

    public /* synthetic */ l10(qz0 qz0Var, byte b) {
        this.a = b;
        this.b = qz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        qz0 qz0Var = this.b;
        switch (b) {
            case 0:
                qz0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                qz0Var.run();
                break;
        }
    }
}
