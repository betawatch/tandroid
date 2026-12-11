// default package

import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public interface q43 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, h33 h33Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);

    void onGetCredential(Context context, az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);

    void onGetCredential(Context context, yt8 yt8Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);

    void onPrepareCredential(az4 az4Var, CancellationSignal cancellationSignal, Executor executor, n43 n43Var);
}
