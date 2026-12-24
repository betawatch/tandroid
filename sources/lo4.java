// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lo4 extends ImageView implements mo4 {
    @Override // mo4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(fp2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
