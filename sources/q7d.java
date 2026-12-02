// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
