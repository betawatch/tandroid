// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class no4 extends ImageView implements oo4 {
    @Override // oo4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(hp2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
