// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rn4 extends ImageView implements sn4 {
    @Override // sn4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(mo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
