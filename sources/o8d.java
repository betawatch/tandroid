// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class o8d {
    public n8d a;

    public o8d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new m8d(ue3.b(i, interpolator, j));
        } else {
            this.a = new k8d(i, interpolator, j);
        }
    }
}
