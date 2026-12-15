// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class crb {
    public static final crb a = new crb();

    public final erb a(Looper looper, Handler.Callback callback) {
        return new erb(new Handler(looper, callback));
    }
}
