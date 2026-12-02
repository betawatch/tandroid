// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public interface i43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, y23 y23Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onGetCredential(Context context, mr8 mr8Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);

    void onPrepareCredential(jy4 jy4Var, CancellationSignal cancellationSignal, Executor executor, e43 e43Var);
}
