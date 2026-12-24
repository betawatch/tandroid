// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public interface a53 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, q33 q33Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);

    void onGetCredential(Context context, vw8 vw8Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);

    void onGetCredential(Context context, xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);

    void onPrepareCredential(xz4 xz4Var, CancellationSignal cancellationSignal, Executor executor, w43 w43Var);
}
