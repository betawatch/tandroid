// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class it2 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
