// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class q7d {
    public p7d a;

    public q7d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new o7d(ae3.b(i, interpolator, j));
        } else {
            this.a = new m7d(i, interpolator, j);
        }
    }
}
