// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class mgd {
    public lgd a;

    public mgd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new kgd(mf3.b(i, interpolator, j));
        } else {
            this.a = new igd(i, interpolator, j);
        }
    }
}
