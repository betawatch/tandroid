// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class no4 extends ImageView implements oo4 {
    @Override // oo4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(hp2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
