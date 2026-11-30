// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs8 b;

    public /* synthetic */ nx8(qs8 qs8Var, byte b) {
        this.a = b;
        this.b = qs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qs8 qs8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = qs8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.Z2(false);
                break;
            default:
                qs8Var.invalidate();
                break;
        }
    }
}
