// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n33 extends n43 {
    public final Context e;
    public d43 f;
    public Executor g;
    public CancellationSignal h;
    public final m33 i;

    public n33(Context context) {
        context.getClass();
        this.e = context;
        this.i = new m33(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }
}
