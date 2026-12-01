// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class gz8 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
