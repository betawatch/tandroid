// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public interface r33 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, h23 h23Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);

    void onGetCredential(Context context, so8 so8Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);

    void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);

    void onPrepareCredential(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, o33 o33Var);
}
