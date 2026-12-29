// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class m3g {
    public l3g a;

    public m3g(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new k3g(pf3.b(i, interpolator, j));
        } else {
            this.a = new h3g(i, interpolator, j);
        }
    }
}
