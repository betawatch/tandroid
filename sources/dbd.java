// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dbd {
    public cbd a;

    public dbd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new bbd(ef3.b(i, interpolator, j));
        } else {
            this.a = new zad(i, interpolator, j);
        }
    }
}
