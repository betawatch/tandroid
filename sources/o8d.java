// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class o8d {
    public n8d a;

    public o8d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new m8d(ue3.b(i, interpolator, j));
        } else {
            this.a = new k8d(i, interpolator, j);
        }
    }
}
