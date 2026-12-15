// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public interface e53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, u33 u33Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, bv8 bv8Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onGetCredential(Context context, qz4 qz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);

    void onPrepareCredential(qz4 qz4Var, CancellationSignal cancellationSignal, Executor executor, a53 a53Var);
}
