// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                RectF rectF = ProfileActivity.Z6;
                profileActivity.a3(false);
                break;
            default:
                uv8Var.invalidate();
                break;
        }
    }
}
