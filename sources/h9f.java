// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class h9f {
    public g9f a;

    public h9f(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new f9f(ji3.b(i, interpolator, j));
        } else {
            this.a = new d9f(i, interpolator, j);
        }
    }
}
