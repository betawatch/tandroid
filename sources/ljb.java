// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ljb {
    public static final ljb a = new ljb();

    public final njb a(Looper looper, Handler.Callback callback) {
        return new njb(new Handler(looper, callback));
    }
}
