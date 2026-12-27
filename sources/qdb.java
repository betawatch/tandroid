// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tdb b;

    public /* synthetic */ qdb(tdb tdbVar, byte b) {
        this.a = b;
        this.b = tdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tdb tdbVar = this.b;
        switch (b) {
            case 0:
                tdbVar.invalidate();
                an.h3(new qdb(tdbVar, (byte) 1));
                break;
            default:
                sdb sdbVar = tdbVar.e;
                if (sdbVar != null) {
                    tdbVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((c59) sdbVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
