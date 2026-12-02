// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
