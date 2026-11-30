// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public interface t23 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, k13 k13Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);

    void onGetCredential(Context context, ko8 ko8Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);

    void onGetCredential(Context context, xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);

    void onPrepareCredential(xv4 xv4Var, CancellationSignal cancellationSignal, Executor executor, q23 q23Var);
}
