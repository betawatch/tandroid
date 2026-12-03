// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public interface j43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, z23 z23Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);

    void onPrepareCredential(ky4 ky4Var, CancellationSignal cancellationSignal, Executor executor, f43 f43Var);
}
