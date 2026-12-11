// default package

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class epb {
    public static final epb a = new epb();

    public final gpb a(Looper looper, Handler.Callback callback) {
        return new gpb(new Handler(looper, callback));
    }
}
