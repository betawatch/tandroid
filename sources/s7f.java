// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s7f {
    public r7f a;

    public s7f(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new q7f(ii3.b(i, interpolator, j));
        } else {
            this.a = new o7f(i, interpolator, j);
        }
    }
}
