// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d53 extends s43 {
    public final Context e;
    public j43 f;
    public Executor g;
    public CancellationSignal h;
    public final s33 i;

    public d53(Context context) {
        context.getClass();
        this.e = context;
        this.i = new s33(this, new Handler(Looper.getMainLooper()), (byte) 3);
    }
}
