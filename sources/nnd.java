// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nnd {
    public mnd a;

    public nnd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new lnd(nh3.b(i, interpolator, j));
        } else {
            this.a = new jnd(i, interpolator, j);
        }
    }
}
