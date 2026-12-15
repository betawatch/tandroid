// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cdd {
    public bdd a;

    public cdd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new add(pf3.b(i, interpolator, j));
        } else {
            this.a = new ycd(i, interpolator, j);
        }
    }
}
