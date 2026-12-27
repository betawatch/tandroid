// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j63 extends j73 {
    public final Context e;
    public a73 f;
    public Executor g;
    public CancellationSignal h;
    public final i63 i;

    public j63(Context context) {
        context.getClass();
        this.e = context;
        this.i = new i63(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
