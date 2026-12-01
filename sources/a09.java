// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev8 b;

    public /* synthetic */ a09(ev8 ev8Var, byte b) {
        this.a = b;
        this.b = ev8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ev8 ev8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = ev8Var.v0;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.a3(false);
                break;
            default:
                ev8Var.invalidate();
                break;
        }
    }
}
