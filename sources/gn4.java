// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gn4 extends ImageView implements hn4 {
    @Override // hn4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(lo2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
