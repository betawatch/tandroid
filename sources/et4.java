// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class et4 extends ImageView implements ft4 {
    @Override // ft4
    public void setInvert(float f) {
        setColorFilter(new PorterDuffColorFilter(gr2.f(f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
    }
}
