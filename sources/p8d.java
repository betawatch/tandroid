// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p8d {
    public o8d a;

    public p8d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new n8d(te3.b(i, interpolator, j));
        } else {
            this.a = new l8d(i, interpolator, j);
        }
    }
}
