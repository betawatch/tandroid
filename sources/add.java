// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class add {
    public zcd a;

    public add(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new ycd(pf3.b(i, interpolator, j));
        } else {
            this.a = new wcd(i, interpolator, j);
        }
    }
}
