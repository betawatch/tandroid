// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rzb {
    public static final rzb a = new rzb();

    public final tzb a(Looper looper, Handler.Callback callback) {
        return new tzb(new Handler(looper, callback));
    }
}
