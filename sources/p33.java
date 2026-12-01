// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public interface p33 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, f23 f23Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, px4 px4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, wq8 wq8Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onPrepareCredential(px4 px4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);
}
