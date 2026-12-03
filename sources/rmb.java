// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class rmb {
    public static final rmb a = new rmb();

    public final tmb a(Looper looper, Handler.Callback callback) {
        return new tmb(new Handler(looper, callback));
    }
}
