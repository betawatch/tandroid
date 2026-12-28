// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rzf {
    public qzf a;

    public rzf(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new pzf(of3.b(i, interpolator, j));
        } else {
            this.a = new nzf(i, interpolator, j);
        }
    }
}
