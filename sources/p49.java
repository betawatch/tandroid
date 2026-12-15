// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz8 b;

    public /* synthetic */ p49(nz8 nz8Var, byte b) {
        this.a = b;
        this.b = nz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nz8 nz8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = nz8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                break;
            default:
                nz8Var.invalidate();
                break;
        }
    }
}
