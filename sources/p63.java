// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class p63 extends q73 {
    public final Context e;
    public g73 f;
    public Executor g;
    public CancellationSignal h;
    public final o63 i;

    public p63(Context context) {
        context.getClass();
        this.e = context;
        this.i = new o63(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
