// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class peb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ peb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.invalidate();
                an.h3(new peb(sebVar, (byte) 1));
                break;
            default:
                reb rebVar = sebVar.e;
                if (rebVar != null) {
                    sebVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((b69) rebVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
