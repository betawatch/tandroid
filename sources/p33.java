// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public interface p33 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, f23 f23Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, xq8 xq8Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onPrepareCredential(ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);
}
