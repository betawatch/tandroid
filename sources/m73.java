// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public interface m73 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, b63 b63Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);

    void onGetCredential(Context context, j39 j39Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);

    void onGetCredential(Context context, y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);

    void onPrepareCredential(y45 y45Var, CancellationSignal cancellationSignal, Executor executor, i73 i73Var);
}
