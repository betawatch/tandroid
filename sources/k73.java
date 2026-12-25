// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public interface k73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, z53 z53Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);

    void onGetCredential(Context context, j29 j29Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);

    void onGetCredential(Context context, w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);

    void onPrepareCredential(w45 w45Var, CancellationSignal cancellationSignal, Executor executor, g73 g73Var);
}
