// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eza b;

    public /* synthetic */ bza(eza ezaVar, byte b) {
        this.a = b;
        this.b = ezaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eza ezaVar = this.b;
        switch (b) {
            case 0:
                ezaVar.invalidate();
                hl.d3(new bza(ezaVar, (byte) 1));
                break;
            default:
                dza dzaVar = ezaVar.e;
                if (dzaVar != null) {
                    ezaVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((qs8) dzaVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    break;
                }
                break;
        }
    }
}
