// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public interface e53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, cv8 cv8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, rz4 rz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onPrepareCredential(rz4 rz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);
}
