// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public interface d73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, t53 t53Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);

    void onGetCredential(Context context, f39 f39Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);

    void onGetCredential(Context context, t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);

    void onPrepareCredential(t45 t45Var, CancellationSignal cancellationSignal, Executor executor, a73 a73Var);
}
