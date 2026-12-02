// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
