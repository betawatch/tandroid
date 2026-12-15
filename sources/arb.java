// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class arb {
    public static final arb a = new arb();

    public final crb a(Looper looper, Handler.Callback callback) {
        return new crb(new Handler(looper, callback));
    }
}
