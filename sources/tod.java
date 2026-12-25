// default package

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tod {
    public sod a;

    public tod(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new rod(qi3.b(i, interpolator, j));
        } else {
            this.a = new ood(i, interpolator, j);
        }
    }
}
