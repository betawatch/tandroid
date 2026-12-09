// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t3b b;

    public /* synthetic */ q3b(t3b t3bVar, byte b) {
        this.a = b;
        this.b = t3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t3b t3bVar = this.b;
        switch (b) {
            case 0:
                t3bVar.invalidate();
                bm.f3(new q3b(t3bVar, (byte) 1));
                break;
            default:
                s3b s3bVar = t3bVar.e;
                if (s3bVar != null) {
                    t3bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((cx8) s3bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.p2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.q2(profileActivity.X6));
                    break;
                }
                break;
        }
    }
}
