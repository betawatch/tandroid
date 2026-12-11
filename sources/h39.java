// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class h39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gy8 b;

    public /* synthetic */ h39(gy8 gy8Var, byte b) {
        this.a = b;
        this.b = gy8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gy8 gy8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = gy8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                break;
            default:
                gy8Var.invalidate();
                break;
        }
    }
}
