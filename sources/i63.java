// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public interface i63 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y43 y43Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var);

    void onGetCredential(Context context, u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var);

    void onGetCredential(Context context, w19 w19Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var);

    void onPrepareCredential(u35 u35Var, CancellationSignal cancellationSignal, Executor executor, e63 e63Var);
}
