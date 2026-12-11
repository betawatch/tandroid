// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p3b b;

    public /* synthetic */ m3b(p3b p3bVar, byte b) {
        this.a = b;
        this.b = p3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p3b p3bVar = this.b;
        switch (b) {
            case 0:
                p3bVar.invalidate();
                am.f3(new m3b(p3bVar, (byte) 1));
                break;
            default:
                o3b o3bVar = p3bVar.e;
                if (o3bVar != null) {
                    p3bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((tw8) o3bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    break;
                }
                break;
        }
    }
}
