// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class o45 extends i73 {
    public final Context e;
    public z63 f;
    public Executor g;
    public CancellationSignal h;
    public final h63 i;

    public o45(Context context) {
        context.getClass();
        this.e = context;
        this.i = new h63(this, new Handler(Looper.getMainLooper()), (byte) 4);
    }
}
