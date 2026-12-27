// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q79 b;

    public /* synthetic */ uc9(q79 q79Var, byte b) {
        this.a = b;
        this.b = q79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q79 q79Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = q79Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                q79Var.invalidate();
                break;
        }
    }
}
