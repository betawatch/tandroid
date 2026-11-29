// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eya b;

    public /* synthetic */ bya(eya eyaVar, byte b) {
        this.a = b;
        this.b = eyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eya eyaVar = this.b;
        switch (b) {
            case 0:
                eyaVar.invalidate();
                hm.c3(new bya(eyaVar, (byte) 1));
                break;
            default:
                dya dyaVar = eyaVar.e;
                if (dyaVar != null) {
                    eyaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((qr8) dyaVar).b;
                    RectF rectF = ProfileActivity.e7;
                    profileActivity.r.setTranslationX(profileActivity.h2(profileActivity.G6, profileActivity.I6));
                    profileActivity.r.setTranslationY(profileActivity.i2(profileActivity.J6));
                    break;
                }
                break;
        }
    }
}
