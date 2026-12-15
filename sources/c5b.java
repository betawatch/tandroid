// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5b b;

    public /* synthetic */ c5b(f5b f5bVar, byte b) {
        this.a = b;
        this.b = f5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f5b f5bVar = this.b;
        switch (b) {
            case 0:
                f5bVar.invalidate();
                bm.f3(new c5b(f5bVar, (byte) 1));
                break;
            default:
                e5b e5bVar = f5bVar.e;
                if (e5bVar != null) {
                    f5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((xx8) e5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    break;
                }
                break;
        }
    }
}
