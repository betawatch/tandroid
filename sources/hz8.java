// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class hz8 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
