// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i0b b;

    public /* synthetic */ f0b(i0b i0bVar, byte b) {
        this.a = b;
        this.b = i0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i0b i0bVar = this.b;
        switch (b) {
            case 0:
                i0bVar.invalidate();
                gl.d3(new f0b(i0bVar, (byte) 1));
                break;
            default:
                h0b h0bVar = i0bVar.e;
                if (h0bVar != null) {
                    i0bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((tt8) h0bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.f2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.g2(profileActivity.E6));
                    break;
                }
                break;
        }
    }
}
