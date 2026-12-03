// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class ht2 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
