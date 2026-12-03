// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o8d {
    public n8d a;

    public o8d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new m8d(te3.b(i, interpolator, j));
        } else {
            this.a = new k8d(i, interpolator, j);
        }
    }
}
