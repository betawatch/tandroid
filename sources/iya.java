// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lya b;

    public /* synthetic */ iya(lya lyaVar, byte b) {
        this.a = b;
        this.b = lyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lya lyaVar = this.b;
        switch (b) {
            case 0:
                lyaVar.invalidate();
                pm.h3(new iya(lyaVar, (byte) 1));
                break;
            default:
                kya kyaVar = lyaVar.e;
                if (kyaVar != null) {
                    lyaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((eu8) kyaVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
