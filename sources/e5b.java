// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h5b b;

    public /* synthetic */ e5b(h5b h5bVar, byte b) {
        this.a = b;
        this.b = h5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h5b h5bVar = this.b;
        switch (b) {
            case 0:
                h5bVar.invalidate();
                bm.f3(new e5b(h5bVar, (byte) 1));
                break;
            default:
                g5b g5bVar = h5bVar.e;
                if (g5bVar != null) {
                    h5bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((zx8) g5bVar).b;
                    RectF rectF = ProfileActivity.s7;
                    profileActivity.r.setTranslationX(profileActivity.q2(profileActivity.U6, profileActivity.W6));
                    profileActivity.r.setTranslationY(profileActivity.r2(profileActivity.X6));
                    break;
                }
                break;
        }
    }
}
