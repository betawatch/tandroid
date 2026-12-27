// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public interface c73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, s53 s53Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var);

    void onGetCredential(Context context, f29 f29Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var);

    void onGetCredential(Context context, s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var);

    void onPrepareCredential(s45 s45Var, CancellationSignal cancellationSignal, Executor executor, z63 z63Var);
}
