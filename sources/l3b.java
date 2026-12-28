// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3b b;

    public /* synthetic */ l3b(o3b o3bVar, byte b) {
        this.a = b;
        this.b = o3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o3b o3bVar = this.b;
        switch (b) {
            case 0:
                o3bVar.invalidate();
                nm.h3(new l3b(o3bVar, (byte) 1));
                break;
            default:
                n3b n3bVar = o3bVar.e;
                if (n3bVar != null) {
                    o3bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((nx8) n3bVar).b;
                    RectF rectF = ProfileActivity.o7;
                    profileActivity.r.setTranslationX(profileActivity.u2(profileActivity.Q6, profileActivity.S6));
                    profileActivity.r.setTranslationY(profileActivity.v2(profileActivity.T6));
                    break;
                }
                break;
        }
    }
}
