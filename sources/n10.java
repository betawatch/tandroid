// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n10 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz0 b;

    public /* synthetic */ n10(vz0 vz0Var, byte b) {
        this.a = b;
        this.b = vz0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        vz0 vz0Var = this.b;
        switch (b) {
            case 0:
                vz0Var.run();
                break;
            default:
                RectF rectF = ProfileActivity.o7;
                vz0Var.run();
                break;
        }
    }
}
