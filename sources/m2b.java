// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p2b b;

    public /* synthetic */ m2b(p2b p2bVar, byte b) {
        this.a = b;
        this.b = p2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p2b p2bVar = this.b;
        switch (b) {
            case 0:
                p2bVar.invalidate();
                pl.e3(new m2b(p2bVar, (byte) 1));
                break;
            default:
                o2b o2bVar = p2bVar.e;
                if (o2bVar != null) {
                    p2bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((sv8) o2bVar).b;
                    RectF rectF = ProfileActivity.a7;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.C6, profileActivity.E6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.F6));
                    break;
                }
                break;
        }
    }
}
