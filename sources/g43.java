// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public interface g43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, x23 x23Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);

    void onGetCredential(Context context, s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);

    void onGetCredential(Context context, su8 su8Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);

    void onPrepareCredential(s05 s05Var, CancellationSignal cancellationSignal, Executor executor, c43 c43Var);
}
