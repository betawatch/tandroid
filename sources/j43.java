// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public interface j43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, vs8 vs8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onPrepareCredential(sy4 sy4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);
}
