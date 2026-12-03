// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv8 b;

    public /* synthetic */ r09(uv8 uv8Var, byte b) {
        this.a = b;
        this.b = uv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv8 uv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = uv8Var.v0;
                RectF rectF = ProfileActivity.a7;
                profileActivity.a3(false);
                break;
            default:
                uv8Var.invalidate();
                break;
        }
    }
}
