// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class eob {
    public static final eob a = new eob();

    public final gob a(Looper looper, Handler.Callback callback) {
        return new gob(new Handler(looper, callback));
    }
}
