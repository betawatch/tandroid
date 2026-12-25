// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class n10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz0 b;

    public /* synthetic */ n10(uz0 uz0Var, byte b) {
        this.a = b;
        this.b = uz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uz0 uz0Var = this.b;
        switch (b) {
            case 0:
                uz0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                uz0Var.run();
                break;
        }
    }
}
