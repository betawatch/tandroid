// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class n29 {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
