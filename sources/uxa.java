// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xxa b;

    public /* synthetic */ uxa(xxa xxaVar, byte b) {
        this.a = b;
        this.b = xxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xxa xxaVar = this.b;
        switch (b) {
            case 0:
                xxaVar.invalidate();
                gl.d3(new uxa(xxaVar, (byte) 1));
                break;
            default:
                wxa wxaVar = xxaVar.e;
                if (wxaVar != null) {
                    xxaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((hr8) wxaVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    break;
                }
                break;
        }
    }
}
