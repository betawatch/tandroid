// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class iv2 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
