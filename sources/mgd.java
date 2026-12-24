// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class mgd {
    public lgd a;

    public mgd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new kgd(mf3.b(i, interpolator, j));
        } else {
            this.a = new igd(i, interpolator, j);
        }
    }
}
