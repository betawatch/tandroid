// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e5d {
    public d5d a;

    public e5d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new c5d(ce3.b(i, interpolator, j));
        } else {
            this.a = new a5d(i, interpolator, j);
        }
    }
}
