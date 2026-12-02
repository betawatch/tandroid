// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
