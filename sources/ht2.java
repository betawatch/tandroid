// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class ht2 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
