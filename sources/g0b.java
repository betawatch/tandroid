// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j0b b;

    public /* synthetic */ g0b(j0b j0bVar, byte b) {
        this.a = b;
        this.b = j0bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j0b j0bVar = this.b;
        switch (b) {
            case 0:
                j0bVar.invalidate();
                gl.d3(new g0b(j0bVar, (byte) 1));
                break;
            default:
                i0b i0bVar = j0bVar.e;
                if (i0bVar != null) {
                    j0bVar.getVisibilityFactor();
                    ProfileActivity profileActivity = ((ut8) i0bVar).b;
                    RectF rectF = ProfileActivity.Z6;
                    profileActivity.r.setTranslationX(profileActivity.g2(profileActivity.B6, profileActivity.D6));
                    profileActivity.r.setTranslationY(profileActivity.h2(profileActivity.E6));
                    break;
                }
                break;
        }
    }
}
