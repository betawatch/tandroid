// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kad {
    public jad a;

    public kad(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new iad(ze3.b(i, interpolator, j));
        } else {
            this.a = new gad(i, interpolator, j);
        }
    }
}
