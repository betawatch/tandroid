// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class bx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls8 b;

    public /* synthetic */ bx8(ls8 ls8Var, byte b) {
        this.a = b;
        this.b = ls8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls8 ls8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.w0;
                ProfileActivity profileActivity = ls8Var.y0;
                RectF rectF = ProfileActivity.o7;
                profileActivity.x3(false);
                break;
            default:
                ls8Var.invalidate();
                break;
        }
    }
}
