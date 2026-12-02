// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public abstract class hz8 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
