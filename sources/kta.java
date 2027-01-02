// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nta b;

    public /* synthetic */ kta(nta ntaVar, byte b) {
        this.a = b;
        this.b = ntaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.invalidate();
                pm.h3(new kta(ntaVar, (byte) 1));
                break;
            default:
                mta mtaVar = ntaVar.e;
                if (mtaVar != null) {
                    ntaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((br8) mtaVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
