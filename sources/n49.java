// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz8 b;

    public /* synthetic */ n49(lz8 lz8Var, byte b) {
        this.a = b;
        this.b = lz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lz8 lz8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = lz8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.l3(false);
                break;
            default:
                lz8Var.invalidate();
                break;
        }
    }
}
