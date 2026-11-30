// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public interface v23 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, l13 l13Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);

    void onGetCredential(Context context, sp8 sp8Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);

    void onGetCredential(Context context, sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);

    void onPrepareCredential(sw4 sw4Var, CancellationSignal cancellationSignal, Executor executor, s23 s23Var);
}
