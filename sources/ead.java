// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ead {
    public dad a;

    public ead(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new cad(te3.b(i, interpolator, j));
        } else {
            this.a = new aad(i, interpolator, j);
        }
    }
}
