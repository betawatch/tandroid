// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pcd {
    public ocd a;

    public pcd(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new ncd(pf3.b(i, interpolator, j));
        } else {
            this.a = new lcd(i, interpolator, j);
        }
    }
}
