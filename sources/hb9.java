// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g69 b;

    public /* synthetic */ hb9(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = g69Var.y0;
                RectF rectF = ProfileActivity.v7;
                profileActivity.s3(false);
                break;
            default:
                g69Var.invalidate();
                break;
        }
    }
}
