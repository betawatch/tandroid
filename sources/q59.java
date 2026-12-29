// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class q59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r09 b;

    public /* synthetic */ q59(r09 r09Var, byte b) {
        this.a = b;
        this.b = r09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r09 r09Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = r09Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                r09Var.invalidate();
                break;
        }
    }
}
