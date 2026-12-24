// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cqd {
    public bqd a;

    public cqd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new aqd(si3.b(i, interpolator, j));
        } else {
            this.a = new ypd(i, interpolator, j);
        }
    }
}
