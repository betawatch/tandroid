// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public interface i43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, iy4 iy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, lr8 lr8Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onPrepareCredential(iy4 iy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);
}
