// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv8 b;

    public /* synthetic */ q09(tv8 tv8Var, byte b) {
        this.a = b;
        this.b = tv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tv8 tv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = tv8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.a3(false);
                break;
            default:
                tv8Var.invalidate();
                break;
        }
    }
}
