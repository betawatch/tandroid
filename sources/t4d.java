// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t4d {
    public s4d a;

    public t4d(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new r4d(dd3.b(i, interpolator, j));
        } else {
            this.a = new p4d(i, interpolator, j);
        }
    }
}
