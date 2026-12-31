// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bbg {
    public abg a;

    public bbg(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new zag(yd3.b(i, interpolator, j));
        } else {
            this.a = new xag(i, interpolator, j);
        }
    }
}
