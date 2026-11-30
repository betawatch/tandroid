// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class l6d {
    public k6d a;

    public l6d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new j6d(gd3.b(i, interpolator, j));
        } else {
            this.a = new h6d(i, interpolator, j);
        }
    }
}
