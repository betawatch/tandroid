// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g00 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy0 b;

    public /* synthetic */ g00(iy0 iy0Var, byte b) {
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
