// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tl4 extends ImageView implements ul4 {
    @Override // ul4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(co2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
