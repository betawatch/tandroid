// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public interface p33 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, f23 f23Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onGetCredential(Context context, xq8 xq8Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);

    void onPrepareCredential(ox4 ox4Var, CancellationSignal cancellationSignal, Executor executor, l33 l33Var);
}
