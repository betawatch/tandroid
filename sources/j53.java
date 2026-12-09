// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j53 extends y43 {
    public final Context e;
    public p43 f;
    public Executor g;
    public CancellationSignal h;
    public final y33 i;

    public j53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new y33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
