// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class p7d {
    public o7d a;

    public p7d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new n7d(ae3.b(i, interpolator, j));
        } else {
            this.a = new l7d(i, interpolator, j);
        }
    }
}
