// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class k09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv8 b;

    public /* synthetic */ k09(qv8 qv8Var, byte b) {
        this.a = b;
        this.b = qv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qv8 qv8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = qv8Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                qv8Var.invalidate();
                break;
        }
    }
}
