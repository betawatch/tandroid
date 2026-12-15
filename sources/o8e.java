// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class o8e {
    public static final o8e b;
    public static final o8e c;
    public final CancellationException a;

    static {
        if (ekf.d) {
            c = null;
            b = null;
        } else {
            c = new o8e(null);
            b = new o8e(null);
        }
    }

    public o8e(CancellationException cancellationException) {
        this.a = cancellationException;
    }
}
