// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class h29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx8 b;

    public /* synthetic */ h29(jx8 jx8Var, byte b) {
        this.a = b;
        this.b = jx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jx8 jx8Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = jx8Var.v0;
                RectF rectF = ProfileActivity.s7;
                profileActivity.k3(false);
                break;
            default:
                jx8Var.invalidate();
                break;
        }
    }
}
