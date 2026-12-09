// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public interface s43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, j33 j33Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);

    void onGetCredential(Context context, cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);

    void onGetCredential(Context context, iu8 iu8Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);

    void onPrepareCredential(cz4 cz4Var, CancellationSignal cancellationSignal, Executor executor, p43 p43Var);
}
