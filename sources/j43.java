// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public interface j43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, z23 z23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onPrepareCredential(ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);
}
