// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c19 b;

    public /* synthetic */ i69(c19 c19Var, byte b) {
        this.a = b;
        this.b = c19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c19 c19Var = this.b;
        switch (b) {
            case 0:
                int i = ProfileStoriesView.t0;
                ProfileActivity profileActivity = c19Var.v0;
                RectF rectF = ProfileActivity.g7;
                profileActivity.n3(false);
                break;
            default:
                c19Var.invalidate();
                break;
        }
    }
}
