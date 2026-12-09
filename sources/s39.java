// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py8 b;

    public /* synthetic */ s39(py8 py8Var, byte b) {
        this.a = b;
        this.b = py8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py8 py8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = py8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.k3(false);
                break;
            default:
                py8Var.invalidate();
                break;
        }
    }
}
